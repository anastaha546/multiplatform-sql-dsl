package org.xtext.example.dbschema.validation;

import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.xtext.validation.Check;
import org.xtext.example.dbschema.dbschema.*;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
/**
 * This class contains custom validation rules.
 */
public class DBSchemaGenValidator extends AbstractDBSchemaGenValidator {
	
	
	@Check
	public void checkUniquePrimaryKey(Table table) {
		long primaryKeyCount = table.getConstraints().stream()
				.filter(constraint -> constraint instanceof PrimaryKey)
				.count();
		if(primaryKeyCount > 1) {
			error("Table can only have one primary key constraint", null);
		}
	}
	
	
	
	@Check
	public void checkDuplicateForeignKeys(Table table) {
	   
	    Set<String> foreignKeySet = new HashSet<>();
	    for (TableConstraint constraint : table.getConstraints()) {
	        if (constraint instanceof ForeignKey) {
	            ForeignKey foreignKey = (ForeignKey) constraint;
	            String foreignKeyIdentifier = foreignKey.getColumn().getName() + "-" + foreignKey.getTable().getName() + "-" + foreignKey.getRefColumn().getName();
	            if (!foreignKeySet.add(foreignKeyIdentifier)) {
	                error("Duplicate foreign key for column '" + foreignKey.getColumn().getName() + "' in table '" + table.getName() + "'", null);
	            }
	        }
	    }
	}
	@Check
	public void checkPrimaryKeyExists(Table table) {
		Optional<TableConstraint> primaryKeyConstraint  = table.getConstraints()
				.stream()
				.filter(constraint -> constraint instanceof PrimaryKey)
				.findFirst();
		 if (!primaryKeyConstraint.isPresent()) {
		      
		      warning("Table '" + table.getName() + "' must have a primary key constraint.",null);
		    }
		
				
				
				
	}

	
	@Check
	public void checkValidColumnDefinition(Column column) {
		if (column.getType() == null) {
	        error("Column '" + column.getName() + "' must have a data type.", 
	             null);
	    }
		if (column.getName() == null || column.getName().isEmpty()) {
	        error("Column name must not be null or empty.", 
	             null);
	    }
		 if (column.getName() != null && !Character.isLetter(column.getName().charAt(0))) {
		        error("Column name '" + column.getName() + "' must start with a letter.", 
		              null);
		}
		if (column.getName() != null && !column.getName().matches("^[A-Za-z_][A-Za-z0-9_]*$")) {
		        error("Column name '" + column.getName() + "' contains invalid characters. " +
		              "It must start with a letter or underscore and contain only alphanumeric characters or underscores.", 
		              null);
		 }
		if (column.getConstraints().stream().anyMatch(c -> c.getAutoIncrement() != null)) {
	        if (!"INTEGER".equalsIgnoreCase(column.getType().getType()) && !"BIGINT".equalsIgnoreCase(column.getType().getType())) {
	            error("Column '" + column.getName() + "' must be of type INTEGER or BIGINT to use AUTO_INCREMENT.", 
	                  null);
	        }
	    }
	}
	@Check
	public void checkPrimaryKeyAndForeignKey(Table table) {
	    for (Column column : table.getColumns()) {
	        // Check if the column is part of the primary key
	        boolean isPrimaryKey = table.getConstraints().stream()
	                .anyMatch(constraint -> constraint instanceof PrimaryKey
	                        && ((PrimaryKey) constraint).getColumn().equals(column));

	        // Check if the column is part of any foreign key
	        boolean isForeignKey = table.getConstraints().stream()
	                .anyMatch(constraint -> constraint instanceof ForeignKey
	                        && ((ForeignKey) constraint).getColumn().equals(column));

	        // If a column is both a primary key and a foreign key, raise an error
	        if (isPrimaryKey && isForeignKey) {
	            error("Column " + column.getName() + " cannot be both a primary key and a foreign key in the same table.", null);
	        }
	    }
	}

	@Check
    public void checkTableNameStartsWithCapital(Table table) {
        if (!Character.isUpperCase(table.getName().charAt(0))) {
            warning("Table name should start with a capital letter", null);
        }
    }

    @Check
    public void checkColumnNamingConvention(Column column) {
        if (!column.getName().matches("[a-z][a-zA-Z0-9_]*")) {
            warning("Column name should start with a lowercase letter and contain only letters, numbers, and underscores", null);
        }
    }

    @Check
    public void checkDatabasePort(DatabaseInfo dbInfo) {
        if (dbInfo.getPort() < 1 || dbInfo.getPort() > 65535) {
            error("Database port must be between 1 and 65535", null);
        }
    }

    @Check
    public void checkUniqueColumnNames(Table table) {
        Set<String> columnNames = new HashSet<>();
        for (Column column : table.getColumns()) {
            if (!columnNames.add(column.getName())) {
                error("Duplicate column name: " + column.getName(), null);
            }
        }
    }

    @Check
    public void checkViewQuery(View view) {
        if (!view.getQuery().toLowerCase().contains("select")) {
            error("View must contain a SELECT statement", null);
        }
    }

    @Check
    public void checkForeignKeyReference(ForeignKey fk) {
        if (fk.getTable() == null || fk.getRefColumn() == null) {
            error("Foreign key must reference existing table and column", null);
        }
    }

    

    @Check
    public void checkIndexColumnCount(Index index) {
        if (index.getColumns().isEmpty()) {
            error("Index must have at least one column", null);
        }
    }

    @Check
    public void checkVarcharSize(Column column) {
        if (column.getType() instanceof SizedType) {
            SizedType sizedType = (SizedType) column.getType();
            if ("VARCHAR".equals(sizedType.getType()) && (sizedType.getSize() <= 0 || sizedType.getSize() > 65535)) {
                error("VARCHAR size must be between 1 and 65535", null);
            }
        }
    }

    @Check
    public void checkDecimalPrecisionScale(Column column) {
        if (column.getType() instanceof SizedType) {
            SizedType sizedType = (SizedType) column.getType();
            if ("DECIMAL".equals(sizedType.getType())) {
                if (sizedType.getPrecision() <= 0 || sizedType.getPrecision() > 65) {
                    error("Decimal precision must be between 1 and 65", null);
                }
                if (sizedType.getScale() < 0 || sizedType.getScale() > sizedType.getPrecision()) {
                    error("Decimal scale must be between 0 and precision", null);
                }
            }
        }
    }
    
    @Check
    public void checkDuplicateTableDefinition(DatabaseSchema schema  ) {
    	Set<String> tableNames = new HashSet<>();
        
        for (SchemaElement element : schema.getElements()) {
            if (element instanceof Table) {
                Table table = (Table) element;
                String tableName = table.getName();
                
                if (!tableNames.add(tableName)) {
                    
                    error("Duplicate table definition: Table '" + tableName + "' is defined more than once", 
                          null);  
                }
            }
        }
    }
    @Check
    public void checkDuplicateTableDefinitions(DatabaseSchema schema) {
        Map<String, Table> tableDefinitions = new HashMap<>();
        
        for (SchemaElement element : schema.getElements()) {
            if (element instanceof Table) {
                Table table = (Table) element;
                String tableName = table.getName();
                
                if (tableDefinitions.containsKey(tableName)) {
  
                    error("Table '" + tableName + "' is already defined", 
                          table, 
                          DbschemaPackage.Literals.TABLE__NAME, 
                          DbschemaValidator.DUPLICATE_TABLE);  
                  
                    warning("Original definition of table '" + tableName + "'",
                           tableDefinitions.get(tableName),
                           DbschemaPackage.Literals.TABLE__NAME,
                           DbschemaValidator.DUPLICATE_TABLE);
                } else {
                    tableDefinitions.put(tableName, table);
                }
            }
        }
    }


    public interface DbschemaValidator {
        String DUPLICATE_TABLE = "duplicate_table";
    }
}