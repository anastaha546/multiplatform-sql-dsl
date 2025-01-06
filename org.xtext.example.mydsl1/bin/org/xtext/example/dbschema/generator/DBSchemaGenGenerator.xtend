package org.xtext.example.dbschema.generator

import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.generator.AbstractGenerator
import org.eclipse.xtext.generator.IFileSystemAccess2
import org.eclipse.xtext.generator.IGeneratorContext
import org.xtext.example.dbschema.dbschema.*
import java.util.Set
import java.util.List
import java.util.HashSet

/**
 * Main generator class for converting database schema definitions into SQL scripts
 * and documentation. Supports multiple database targets including MySQL, PostgreSQL,
 * and Oracle.
 */
class DBSchemaGenGenerator extends AbstractGenerator {

    /**
     * Entry point for the generation process. Takes a resource containing the schema
     * definition and generates corresponding SQL scripts and documentation files.
     */
    override void doGenerate(Resource resource, IFileSystemAccess2 fsa, IGeneratorContext context) {
        val schema = resource.allContents.filter(DatabaseSchema).next
        generateSQL(schema, fsa)
        generateDocs(schema, fsa)
    }
    
    /**
     * Routes the SQL generation to the appropriate database-specific generator
     * based on the target configuration in the schema.
     */
    def generateSQL(DatabaseSchema schema, IFileSystemAccess2 fsa) {
        switch (schema.config?.target) {
            case MYSQL: generateMySQL(schema, fsa)
            case POSTGRESQL: generatePostgreSQL(schema, fsa)
            case ORACLE: generateOracle(schema, fsa)
        }
    }

    /**
     * Generates MySQL-compatible SQL script including database creation,
     * table definitions, views, and database modifications.
     */
    def generateMySQL(DatabaseSchema schema, IFileSystemAccess2 fsa) {
        fsa.generateFile(schema.name + "_mysql.sql", '''
        CREATE DATABASE IF NOT EXISTS «schema.name» 
        CHARACTER SET utf8mb4 
        COLLATE utf8mb4_unicode_ci;
        USE «schema.name»;
        
        SET FOREIGN_KEY_CHECKS=0;
        SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
        
        «FOR table : schema.elements.filter(Table)»
            «generateMySQLTable(table,schema)»
        «ENDFOR»
        
        «FOR view : schema.elements.filter(View)»
            «generateMySQLView(view)»
        «ENDFOR»
        
        «FOR alter : schema.elements.filter(TableAlter)»
            «generateMySQLAlter(alter)»
        «ENDFOR»
        «FOR command : schema.elements.filter(DropCommand)»
            «generateMySQLDropCommand(command)»
        «ENDFOR»
        
        SET FOREIGN_KEY_CHECKS=1;
        ''')
    }

    /**
     * Creates MySQL table definition with columns, constraints, and engine settings.
     */
    def generateMySQLTable(Table table, DatabaseSchema schema) {
        addAuditColumnsToMySQLTable(table, schema)
        '''DROP TABLE IF EXISTS «table.name»;
        CREATE TABLE «table.name» (
            «FOR column : table.columns SEPARATOR ','»
                «generateMySQLColumn(column)»
            «ENDFOR»
            «IF !table.constraints.empty»,
                «FOR constraint : table.constraints SEPARATOR ','»
                    «generateMySQLConstraint(constraint)»
                «ENDFOR»
            «ENDIF»
        ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
    '''
    }

    /**
     * Generates column definition for MySQL tables.
     */
    def generateMySQLColumn(Column column) '''
        «column.name» «getMySQLDataType(column)» «getMySQLConstraints(column)»
    '''

    /**
     * Maps schema data types to MySQL-specific data types.
     */
    def getMySQLDataType(Column column) {
        if (column.type instanceof SimpleType) {
            switch((column.type as SimpleType).type) {
                case 'INTEGER': 'INT'
                case 'BOOL': 'TINYINT(1)'
                case 'DATE': 'DATE'
                case 'TIMESTAMP': 'TIMESTAMP'
                case 'TEXT': 'LONGTEXT'
                default: 'VARCHAR(255)'
            }
        } else if (column.type instanceof SizedType) {
            val sizedType = column.type as SizedType
            switch(sizedType.type) {
                case 'VARCHAR': '''VARCHAR(«sizedType.size»)'''
                case 'DECIMAL': '''DECIMAL(«sizedType.precision»,«sizedType.scale»)'''
            }
        }
    }

    /**
     * Generates MySQL column constraints (NULL, AUTO_INCREMENT, DEFAULT).
     */
    def getMySQLConstraints(Column column) {
        val constraints = newArrayList()
        for (constraint : column.constraints) {
            if (constraint.notNull !== null) constraints.add('NOT NULL')
            if (constraint.autoIncrement !== null) constraints.add('AUTO_INCREMENT')
            if (constraint.^default !== null) {
                val defaultValue = constraint.value
                if (defaultValue instanceof String) {
                    constraints.add('''DEFAULT '«defaultValue»' ''')
                } else {
                    constraints.add('''DEFAULT «defaultValue»''')
                }
            }
        }
        return constraints.join(' ')
    }

    /**
     * Generates table constraints (PRIMARY KEY, FOREIGN KEY, UNIQUE).
     */
    def generateMySQLConstraint(TableConstraint constraint) '''
        «IF constraint instanceof PrimaryKey»
            PRIMARY KEY («constraint.column.name»)
        «ENDIF»
        «IF constraint instanceof ForeignKey»
            CONSTRAINT FK_«(constraint.column.eContainer as Table).name»_«constraint.column.name» 
            FOREIGN KEY («constraint.column.name») 
            REFERENCES «constraint.table.name» («constraint.refColumn.name»)
            «IF constraint.onDelete !== null»ON DELETE «constraint.onDelete.toString»«ENDIF»
            «IF constraint.onUpdate !== null»ON UPDATE «constraint.onUpdate.toString»«ENDIF»
        «ENDIF»
        «IF constraint instanceof UniqueConstraint»
            CONSTRAINT UQ_«(constraint.column.eContainer as Table).name»_«constraint.column.name» 
            UNIQUE («constraint.column.name»)
        «ENDIF»
    '''

    /**
     * Creates view definitions with materialized view support.
     */
    def generateMySQLView(View view) '''
        DROP VIEW IF EXISTS «view.name»;
        CREATE«IF view.isMaterialized == YesNo.YES» MATERIALIZED«ENDIF» VIEW «view.name» AS «view.query»;
    '''

    /**
     * Handles table alterations for MySQL.
     */
    def generateMySQLAlter(TableAlter alter) '''
        ALTER TABLE «alter.table.name»
        «FOR mod : alter.modifications SEPARATOR ','» 
            «dispatch_generateMySQLTableModification(mod)»
        «ENDFOR»;
    '''

    def dispatch dispatch_generateMySQLTableModification(RenameColumnModification mod) '''
        CHANGE COLUMN «mod.oldName» «mod.newName»
    '''

    def dispatch dispatch_generateMySQLTableModification(AddColumnModification mod) '''
        ADD COLUMN «mod.column.name» «getMySQLDataType(mod.column)» «getMySQLConstraints(mod.column)»
    '''

    def dispatch dispatch_generateMySQLTableModification(DropColumnModification mod) '''
        DROP COLUMN «mod.name»
    '''

    def dispatch dispatch_generateMySQLTableModification(ModifyColumnModification mod) '''
        MODIFY COLUMN «mod.column.name» «getMySQLDataType(mod.column)» «getMySQLConstraints(mod.column)»
    '''

    def generateMySQLConstraintName(TableConstraint constraint) '''
        «IF constraint instanceof PrimaryKey»
            PK_«(constraint.column.eContainer as Table).name»
        «ELSEIF constraint instanceof ForeignKey»
            FK_«(constraint.column.eContainer as Table).name»_«constraint.column.name»
        «ELSEIF constraint instanceof UniqueConstraint»
            UQ_«(constraint.column.eContainer as Table).name»_«constraint.column.name»
        «ENDIF»
    '''

    /**
     * Generates table drop commands with CASCADE/RESTRICT options.
     */
    def generateMySQLDropCommand(DropCommand command) '''
        «IF command instanceof DropTableCommand»
            DROP TABLE «IF command.dropMode == DropMode.RESTRICT»IF EXISTS «ENDIF»
            `«command.table.name»` «IF command.dropMode == DropMode.CASCADE»CASCADE«ENDIF»;
        «ENDIF»
    '''

    /**
     * Generates PostgreSQL-compatible SQL script with schema creation.
     */
    def generatePostgreSQL(DatabaseSchema schema, IFileSystemAccess2 fsa) {
        fsa.generateFile(schema.name + "_postgresql.sql", '''
        DROP SCHEMA IF EXISTS "«schema.name»" CASCADE;
        CREATE SCHEMA "«schema.name»";
        SET search_path TO "«schema.name»";
        
        «FOR table : schema.elements.filter(Table)»«generatePostgreSQLTable(table)»«ENDFOR»
        «FOR view : schema.elements.filter(View)»«generatePostgreSQLView(view)»«ENDFOR»
        «FOR sequence : schema.elements.filter(Sequence)»«generatePostgreSQLSequence(sequence)»«ENDFOR»
        «FOR trigger : schema.elements.filter(Trigger)»«generatePostgreSQLTrigger(trigger)»«ENDFOR»
        «FOR procedure : schema.elements.filter(StoredProcedure)»«generatePostgreSQLStoredProcedure(procedure)»«ENDFOR»
        «FOR alter : schema.elements.filter(TableAlter)»«generatePostgreSQLAlter(alter)»«ENDFOR»
        «FOR command : schema.elements.filter(DropCommand)»«generatePostgreSQLDropCommand(command)»«ENDFOR»
        ''')
    }

    def generatePostgreSQLAlter(TableAlter alter) '''
        -- Altering table «alter.table.name»
        «FOR mod : alter.modifications SEPARATOR ';'»
            ALTER TABLE "«alter.table.name»"
            «dispatch_generatePostgreSQLTableModification(mod)»
        «ENDFOR»;
    '''

    def generatePostgreSQLColumn(Column column) '''
        "«column.name»" «getPostgreSQLDataType(column)» «getPostgreSQLConstraints(column)»
    '''

    def getPostgreSQLDataType(Column column) {
        if (column.constraints.exists[autoIncrement !== null]) {
            return 'SERIAL'
        }
        if (column.type instanceof SimpleType) {
            switch((column.type as SimpleType).type) {
                case 'INTEGER': 'INTEGER'
                case 'BOOL': 'BOOLEAN'
                case 'DATE': 'DATE'
                case 'TIMESTAMP': 'TIMESTAMP'
                case 'TEXT': 'TEXT'
                default: 'VARCHAR(255)'
            }
        } else if (column.type instanceof SizedType) {
            val sizedType = column.type as SizedType
            switch(sizedType.type) {
                case 'VARCHAR': '''VARCHAR(«sizedType.size»)'''
                case 'DECIMAL': '''NUMERIC(«sizedType.precision»,«sizedType.scale»)'''
            }
        }
    }

    def getPostgreSQLConstraints(Column column) {
        val constraints = newArrayList()
        for (constraint : column.constraints) {
            if (constraint.notNull !== null) constraints.add('NOT NULL')
            if (constraint.^default !== null) {
                if (constraint.value instanceof String) {
                    constraints.add('''DEFAULT '«constraint.value»' ''')
                } else {
                    constraints.add('''DEFAULT «constraint.value»''')
                }
            }
        }
        return constraints.join(' ')
    }

    def generatePostgreSQLConstraint(TableConstraint constraint) '''
        «IF constraint instanceof PrimaryKey»
            CONSTRAINT "PK_«(constraint.column.eContainer as Table).name»" PRIMARY KEY ("«constraint.column.name»")
        «ENDIF»
        «IF constraint instanceof ForeignKey»
            CONSTRAINT "FK_«(constraint.column.eContainer as Table).name»_«constraint.column.name»" 
            FOREIGN KEY ("«constraint.column.name»") 
            REFERENCES "«constraint.table.name»" ("«constraint.refColumn.name»")
            «IF constraint.onDelete !== null»ON DELETE «constraint.onDelete»«ENDIF»
            «IF constraint.onUpdate !== null»ON UPDATE «constraint.onUpdate»«ENDIF»
        «ENDIF»
        «IF constraint instanceof UniqueConstraint»
            CONSTRAINT "UQ_«(constraint.column.eContainer as Table).name»_«constraint.column.name»" 
            UNIQUE ("«constraint.column.name»")
        «ENDIF»
    '''

    def generatePostgreSQLView(View view) '''
        DROP VIEW IF EXISTS "«view.name»" CASCADE;
        CREATE«IF view.isMaterialized == YesNo.YES» MATERIALIZED«ENDIF» VIEW "«view.name»" AS «view.query»;
    '''

    def generatePostgreSQLSequence(Sequence sequence) '''
        CREATE SEQUENCE "«sequence.name»"
        START WITH «sequence.start»
        INCREMENT BY «sequence.increment»
        «IF sequence.cycleEnabled == YesNo.YES»CYCLE«ENDIF»;
    '''

    def generatePostgreSQLTrigger(Trigger trigger) '''
        CREATE OR REPLACE FUNCTION "«trigger.name»_function"()
        RETURNS TRIGGER AS $$
        BEGIN
            «trigger.action»
            RETURN NEW;
        END;
        $$ LANGUAGE plpgsql;

        DROP TRIGGER IF EXISTS "«trigger.name»" ON "«trigger.table.name»";
        CREATE TRIGGER "«trigger.name»"
        «trigger.timing» «trigger.event»
        ON "«trigger.table.name»"
        FOR EACH ROW
        EXECUTE FUNCTION "«trigger.name»_function"();
    '''

    def generatePostgreSQLStoredProcedure(StoredProcedure procedure) '''
        CREATE OR REPLACE PROCEDURE "«procedure.name»"(
            «FOR param : procedure.parameters SEPARATOR ','»
                «param.name» «param.type»
            «ENDFOR»
        )
        LANGUAGE «procedure.language»
        AS $$
            «procedure.body»
        $$;
    '''
// Column modifications in PostgreSQL 
def dispatch dispatch_generatePostgreSQLTableModification(AddColumnModification mod) '''
    ADD COLUMN "«mod.column.name»" «getPostgreSQLDataType(mod.column)» «getPostgreSQLConstraints(mod.column)»
'''

def dispatch dispatch_generatePostgreSQLTableModification(DropColumnModification mod) '''
    DROP COLUMN "«mod.name»" CASCADE
'''

def dispatch dispatch_generatePostgreSQLTableModification(ModifyColumnModification mod) '''
    -- PostgreSQL handles column modifications as separate commands
    ALTER COLUMN "«mod.column.name»" TYPE «getPostgreSQLDataType(mod.column)»,
    ALTER COLUMN "«mod.column.name»" «IF mod.column.constraints.exists[notNull !== null]»SET NOT NULL«ELSE»DROP NOT NULL«ENDIF»
    «IF mod.column.constraints.exists[^default !== null]»,
    ALTER COLUMN "«mod.column.name»" SET DEFAULT «mod.column.constraints.findFirst[^default !== null].value»
    «ENDIF»
'''

def dispatch dispatch_generatePostgreSQLTableModification(RenameColumnModification mod) '''
    RENAME COLUMN "«mod.oldName»" TO "«mod.newName»"
'''
def generatePostgreSQLTable(Table table) '''
    DROP TABLE IF EXISTS "«table.name»" CASCADE;
    CREATE TABLE "«table.name»" (
        «FOR column : table.columns SEPARATOR ','»
            «generatePostgreSQLColumn(column)»
        «ENDFOR»«IF !table.constraints.empty»,
            «FOR constraint : table.constraints SEPARATOR ','»
                «generatePostgreSQLConstraint(constraint)»
            «ENDFOR»
        «ENDIF»
    );
'''
def generatePostgreSQLDropCommand(DropCommand command) '''
    «IF command instanceof DropTableCommand»
        DROP TABLE IF EXISTS "«command.table.name»"
        «IF command.dropMode !== null»«command.dropMode.toString»«ENDIF»;
    «ENDIF»
'''
// Oracle logic 
	
	
	def generateOracle(DatabaseSchema schema, IFileSystemAccess2 fsa) {
   fsa.generateFile(schema.name + "_oracle.sql", '''
   ALTER SESSION SET "_ORACLE_SCRIPT"=true;
   
   «FOR table : schema.elements.filter(Table)»
       «generateOracleTable(table)»
   «ENDFOR»
   «FOR view : schema.elements.filter(View)»
       «generateOracleView(view)»
   «ENDFOR»
   «FOR trigger : schema.elements.filter(Trigger)»
       «generateOracleTrigger(trigger)»
   «ENDFOR»
   «FOR procedure : schema.elements.filter(StoredProcedure)»
       «generateOracleProcedure(procedure)»
   «ENDFOR»
   «FOR alter : schema.elements.filter(TableAlter)»
   	   «generateOracleAlter(alter)»
   «ENDFOR»*
   «FOR command : schema.elements.filter(DropCommand)»
               «generateOracleDropCommand(command)»
   «ENDFOR»
   
   ''')
}


def generateOracleTable(Table table) '''
   DROP TABLE "«table.name»" CASCADE CONSTRAINTS;
   CREATE TABLE "«table.name»" (
       «FOR column : table.columns SEPARATOR ','»
           "«column.name»" «getOracleDataType(column)» «getOracleConstraints(column)»
       «ENDFOR»
       «IF !table.constraints.empty»,
           «FOR constraint : table.constraints SEPARATOR ','»
               «generateOracleConstraint(constraint)»
           «ENDFOR»
       «ENDIF»
   );
   «generateOracleSequences(table)»
'''

def generateOracleAlter(TableAlter alter) '''
    -- Modifying table «alter.table.name»
    «FOR mod : alter.modifications SEPARATOR ';'»
        ALTER TABLE "«alter.table.name»"
        «dispatch_generateOracleTableModification(mod)»
    «ENDFOR»;
'''
// Oracle handles column additions with parentheses syntax
def dispatch dispatch_generateOracleTableModification(AddColumnModification mod) '''
    ADD ("«mod.column.name»" «getOracleDataType(mod.column)» «getOracleConstraints(mod.column)»)
'''
// Oracle's DROP COLUMN syntax - no need for CASCADE by default
def dispatch dispatch_generateOracleTableModification(DropColumnModification mod) '''
    DROP COLUMN "«mod.name»"
'''

// Oracle's MODIFY syntax allows multiple column attributes to be modified at once
def dispatch dispatch_generateOracleTableModification(ModifyColumnModification mod) '''
    MODIFY ("«mod.column.name»" «getOracleDataType(mod.column)» «getOracleConstraints(mod.column)»)
'''

// Oracle's RENAME COLUMN
def dispatch dispatch_generateOracleTableModification(RenameColumnModification mod) '''
    RENAME COLUMN "«mod.oldName»" TO "«mod.newName»"
'''
def getOracleDataType(Column column) {
   if (column.type instanceof SimpleType) {
       switch((column.type as SimpleType).type) {
           case 'INTEGER': 'NUMBER(10)'
           case 'BOOL': 'NUMBER(1)'
           case 'DATE': 'DATE'
           case 'TIMESTAMP': 'TIMESTAMP'
           case 'TEXT': 'CLOB'
           default: 'VARCHAR2(255)'
       }
   } else if (column.type instanceof SizedType) {
       val sizedType = column.type as SizedType
       switch(sizedType.type) {
           case 'VARCHAR': '''VARCHAR2(«sizedType.size»)'''
           case 'DECIMAL': '''NUMBER(«sizedType.precision», «sizedType.scale»)'''
       }
   }
}

def getOracleConstraints(Column column) {
   val constraints = newArrayList()
   for (constraint : column.constraints) {
       if (constraint.notNull !== null) constraints.add('NOT NULL')
       if (constraint.^default !== null) {
           if (constraint.value instanceof String) {
               constraints.add('''DEFAULT '«constraint.value»' ''')
           } else {
               constraints.add('''DEFAULT «constraint.value»''')
           }
       }
   }
   return constraints.join(' ')
}

def generateOracleConstraint(TableConstraint constraint) '''
   «IF constraint instanceof PrimaryKey»
       CONSTRAINT "PK_«(constraint.column.eContainer as Table).name»" PRIMARY KEY ("«constraint.column.name»")
   «ENDIF»
   «IF constraint instanceof ForeignKey»
       CONSTRAINT "FK_«(constraint.column.eContainer as Table).name»_«constraint.column.name»" 
       FOREIGN KEY ("«constraint.column.name»")
       REFERENCES "«constraint.table.name»" ("«constraint.refColumn.name»")
       «IF constraint.onDelete !== null»ON DELETE «constraint.onDelete»«ENDIF»
   «ENDIF»
   «IF constraint instanceof UniqueConstraint»
       CONSTRAINT "UQ_«(constraint.column.eContainer as Table).name»_«constraint.column.name»" 
       UNIQUE ("«constraint.column.name»")
   «ENDIF»
'''

def generateOracleSequences(Table table) '''
   «FOR column : table.columns»
       «IF column.constraints.exists[autoIncrement !== null]»
           CREATE SEQUENCE "SEQ_«table.name»_«column.name»"
           START WITH 1
           INCREMENT BY 1
           NOCACHE
           NOCYCLE;

           CREATE OR REPLACE TRIGGER "TRG_«table.name»_«column.name»"
           BEFORE INSERT ON "«table.name»"
           FOR EACH ROW
           BEGIN
               IF :NEW."«column.name»" IS NULL THEN
                   :NEW."«column.name»" := "SEQ_«table.name»_«column.name»".NEXTVAL;
               END IF;
           END;
           /
       «ENDIF»
   «ENDFOR»
'''

def generateOracleView(View view) '''
   DROP VIEW "«view.name»";
   CREATE«IF view.isMaterialized == YesNo.YES» MATERIALIZED«ENDIF» VIEW "«view.name»" AS
   «view.query»;
'''

def generateOracleTrigger(Trigger trigger) '''
   CREATE OR REPLACE TRIGGER "«trigger.name»"
   «trigger.timing» «trigger.event» ON "«trigger.table.name»"
   FOR EACH ROW
   BEGIN
       «trigger.action»
   END;
   /
'''

def generateOracleProcedure(StoredProcedure procedure) '''
   CREATE OR REPLACE PROCEDURE "«procedure.name»"(
       «FOR param : procedure.parameters SEPARATOR ','»
           «param.name» IN «param.type»
       «ENDFOR»
   ) AS
   BEGIN
       «procedure.body»
   END;
   /
'''
 def generateOracleDropCommand(DropCommand command) '''
    «IF command instanceof DropTableCommand»
        DROP TABLE "«command.table.name»" 
        «IF command.dropMode == DropMode.CASCADE»CASCADE CONSTRAINTS«ENDIF»;
    «ENDIF»
'''	
	
	// generate the documentation file
  def generateDocs(DatabaseSchema schema, IFileSystemAccess2 fsa) {
    fsa.generateFile(schema.name + "_documentation.md", '''
        # Database Schema Documentation: «schema.name»
        
        ## Schema Diagram
        
        «generateASCIISchema(schema)»
        
        
        ## Schema relationships
        «generateRelationshipsDescription(schema)»
    ''')
}




def generateASCIISchema(DatabaseSchema schema) '''
    «val tables = schema.elements.filter(Table).toList»
    «generateTablesWithRelations(tables)»
'''
def generateRelationshipsDescription(DatabaseSchema schema) '''
    «FOR table : schema.elements.filter(Table)»
        «FOR constraint : table.constraints.filter(ForeignKey)»
            «table.name» ───[FK: «constraint.column.name»]──→ «constraint.table.name» (references «constraint.refColumn.name»)
        «ENDFOR»
    «ENDFOR»
'''
def generateTablesWithRelations(List<Table> tables) '''
    «FOR table : tables»
    ╔════════════════════════╗
    ║     «table.name.padCenter(14)»     ║
    ╠════════════════════════╣
    «FOR column : table.columns»
    ║ «generateColumnDef(column)» ║«generateRelationLine(table, column, tables)»
    «ENDFOR»
    ╚════════════════════════╝
    
    «ENDFOR»
'''

def generateColumnDef(Column column) {
    val prefix = if(isPrimaryKey(column)) "PK " 
                 else if(isForeignKey(column)) "FK " 
                 else "   "
    (prefix + column.name + ": " + getMermaidDataType(column.type)).padRight(20)
}

def getMermaidDataType(DataType type) {
    if (type instanceof SimpleType) {
        switch(type.type) {
            case 'INTEGER': 'integer'
            case 'BOOL': 'boolean'
            case 'DATE': 'date'
            case 'TIMESTAMP': 'timestamp'
            case 'TEXT': 'text'
            default: 'varchar(255)'
        }
    } else if (type instanceof SizedType) {
        switch(type.type) {
            case 'VARCHAR': '''varchar(«(type as SizedType).size»)'''
            case 'DECIMAL': '''decimal(«(type as SizedType).precision»,«(type as SizedType).scale»)'''
            default: 'varchar(255)'
        }
    }
}

def generateRelationLine(Table table, Column column, List<Table> tables) {
    val sb = new StringBuilder
    if (isForeignKey(column)) {
        val fk = getForeignKey(table, column)
        if (fk !== null) {
            val targetTable = fk.table
            val targetIndex = tables.indexOf(targetTable)
            val currentIndex = tables.indexOf(table)
            if (targetIndex < currentIndex) {
                if (targetIndex == currentIndex - 1) {
                    sb.append("")
                }
            }
        }
    }
    sb.toString
}

def getForeignKey(Table table, Column column) {
    table.constraints.filter(ForeignKey).findFirst[it.column == column]
}

def padCenter(String str, int width) {
    val padding = width - str.length
    val leftPad = padding / 2
    val rightPad = padding - leftPad
    return " ".repeat(leftPad) + str + " ".repeat(rightPad)
}

def padRight(String str, int width) {
    val padding = width - str.length
    return if (padding > 0) str + " ".repeat(padding) else str
}

def isPrimaryKey(Column column) {
    val table = column.eContainer as Table
    table.constraints.exists[c | c instanceof PrimaryKey && (c as PrimaryKey).column == column]
}

def isForeignKey(Column column) {
    val table = column.eContainer as Table
    table.constraints.exists[c | c instanceof ForeignKey && (c as ForeignKey).column == column]
}
//  audit records for MySQL
def addAuditColumnsToMySQLTable(Table table, DatabaseSchema schema) {
    val auditPatterns = schema.patterns.filter[
        type == PatternType.AUDIT && 
        tables.contains(table)
    ]
    
    if (!auditPatterns.empty) {
        val auditColumns = newArrayList(
            createColumn('created_at', 'TIMESTAMP DEFAULT CURRENT_TIMESTAMP', table),
            createColumn('created_by', 'VARCHAR(100) DEFAULT NULL', table),
            createColumn('updated_at', 'TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP', table),
            createColumn('updated_by', 'VARCHAR(100) DEFAULT NULL', table)
        )
        
        // Add audit columns to the table
        table.columns.addAll(auditColumns)
    }
}

//  audit records for PostgreSQL
def addAuditColumnsToPostgreSQLTable(Table table, DatabaseSchema schema) {
    val auditPatterns = schema.patterns.filter[
        type == PatternType.AUDIT && 
        tables.contains(table)
    ]
    
    if (!auditPatterns.empty) {
        val auditColumns = newArrayList(
            createColumn('created_at', 'TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP', table),
            createColumn('created_by', 'VARCHAR(100) DEFAULT NULL', table),
            createColumn('updated_at', 'TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP', table),
            createColumn('updated_by', 'VARCHAR(100) DEFAULT NULL', table)
        )
        
        table.columns.addAll(auditColumns)
    }
}

// audit records for Oracle
def addAuditColumnsToOracleTable(Table table, DatabaseSchema schema) {
    val auditPatterns = schema.patterns.filter[
        type == PatternType.AUDIT && 
        tables.contains(table)
    ]
    
    if (!auditPatterns.empty) {
        val auditColumns = newArrayList(
            createColumn('created_at', 'TIMESTAMP DEFAULT SYSTIMESTAMP', table),
            createColumn('created_by', 'VARCHAR2(100) DEFAULT NULL', table),
            createColumn('updated_at', 'TIMESTAMP DEFAULT SYSTIMESTAMP', table),
            createColumn('updated_by', 'VARCHAR2(100) DEFAULT NULL', table)
        )
        
        // Add audit columns to the table
        table.columns.addAll(auditColumns)
    }
}

// Utility method to create a column
def createColumn(String name, String type, Table table) {
    val column = DbschemaFactory.eINSTANCE.createColumn
    column.name = name
    
    // Parse the type
    val simpleType = DbschemaFactory.eINSTANCE.createSimpleType
    simpleType.type = 'TEXT' // Default
    
    //column type based on the input
    if (type.startsWith('VARCHAR') || type.startsWith('VARCHAR2')) {
        val sizedType = DbschemaFactory.eINSTANCE.createSizedType
        sizedType.type = 'VARCHAR'
        sizedType.size = Integer.parseInt(type.replaceAll("\\D", ""))
        column.type = sizedType
    } else if (type.contains('TIMESTAMP')) {
        val simpleTimestampType = DbschemaFactory.eINSTANCE.createSimpleType
        simpleTimestampType.type = 'TIMESTAMP'
        column.type = simpleTimestampType
    }
    

    if (type.contains('DEFAULT NULL')) {
        val defaultConstraint = DbschemaFactory.eINSTANCE.createColumnConstraint
        defaultConstraint.^default = 'NULL'
        column.constraints.add(defaultConstraint)
    }
    
    return column
}
    


}