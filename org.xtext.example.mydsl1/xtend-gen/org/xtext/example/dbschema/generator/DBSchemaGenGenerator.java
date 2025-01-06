package org.xtext.example.dbschema.generator;

import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtend2.lib.StringConcatenation;
import org.eclipse.xtext.generator.AbstractGenerator;
import org.eclipse.xtext.generator.IFileSystemAccess2;
import org.eclipse.xtext.generator.IGeneratorContext;
import org.eclipse.xtext.xbase.lib.CollectionLiterals;
import org.eclipse.xtext.xbase.lib.Functions.Function1;
import org.eclipse.xtext.xbase.lib.IterableExtensions;
import org.eclipse.xtext.xbase.lib.XbaseGenerated;
import org.xtext.example.dbschema.dbschema.AddColumnModification;
import org.xtext.example.dbschema.dbschema.Column;
import org.xtext.example.dbschema.dbschema.ColumnConstraint;
import org.xtext.example.dbschema.dbschema.DataType;
import org.xtext.example.dbschema.dbschema.DatabaseConfig;
import org.xtext.example.dbschema.dbschema.DatabaseSchema;
import org.xtext.example.dbschema.dbschema.DatabaseType;
import org.xtext.example.dbschema.dbschema.DbschemaFactory;
import org.xtext.example.dbschema.dbschema.DropColumnModification;
import org.xtext.example.dbschema.dbschema.DropCommand;
import org.xtext.example.dbschema.dbschema.DropMode;
import org.xtext.example.dbschema.dbschema.DropTableCommand;
import org.xtext.example.dbschema.dbschema.ForeignKey;
import org.xtext.example.dbschema.dbschema.ModifyColumnModification;
import org.xtext.example.dbschema.dbschema.PatternType;
import org.xtext.example.dbschema.dbschema.PrimaryKey;
import org.xtext.example.dbschema.dbschema.ProcedureParameter;
import org.xtext.example.dbschema.dbschema.ReferentialAction;
import org.xtext.example.dbschema.dbschema.RenameColumnModification;
import org.xtext.example.dbschema.dbschema.SchemaPattern;
import org.xtext.example.dbschema.dbschema.Sequence;
import org.xtext.example.dbschema.dbschema.SimpleType;
import org.xtext.example.dbschema.dbschema.SizedType;
import org.xtext.example.dbschema.dbschema.StoredProcedure;
import org.xtext.example.dbschema.dbschema.Table;
import org.xtext.example.dbschema.dbschema.TableAlter;
import org.xtext.example.dbschema.dbschema.TableConstraint;
import org.xtext.example.dbschema.dbschema.TableModification;
import org.xtext.example.dbschema.dbschema.Trigger;
import org.xtext.example.dbschema.dbschema.TriggerEvent;
import org.xtext.example.dbschema.dbschema.TriggerTiming;
import org.xtext.example.dbschema.dbschema.UniqueConstraint;
import org.xtext.example.dbschema.dbschema.View;
import org.xtext.example.dbschema.dbschema.YesNo;

/**
 * Main generator class for converting database schema definitions into SQL scripts
 * and documentation. Supports multiple database targets including MySQL, PostgreSQL,
 * and Oracle.
 */
@SuppressWarnings("all")
public class DBSchemaGenGenerator extends AbstractGenerator {
  /**
   * Entry point for the generation process. Takes a resource containing the schema
   * definition and generates corresponding SQL scripts and documentation files.
   */
  @Override
  public void doGenerate(final Resource resource, final IFileSystemAccess2 fsa, final IGeneratorContext context) {
    final DatabaseSchema schema = Iterators.<DatabaseSchema>filter(resource.getAllContents(), DatabaseSchema.class).next();
    this.generateSQL(schema, fsa);
    this.generateDocs(schema, fsa);
  }

  /**
   * Routes the SQL generation to the appropriate database-specific generator
   * based on the target configuration in the schema.
   */
  public void generateSQL(final DatabaseSchema schema, final IFileSystemAccess2 fsa) {
    DatabaseConfig _config = schema.getConfig();
    DatabaseType _target = null;
    if (_config!=null) {
      _target=_config.getTarget();
    }
    if (_target != null) {
      switch (_target) {
        case MYSQL:
          this.generateMySQL(schema, fsa);
          break;
        case POSTGRESQL:
          this.generatePostgreSQL(schema, fsa);
          break;
        case ORACLE:
          this.generateOracle(schema, fsa);
          break;
        default:
          break;
      }
    }
  }

  /**
   * Generates MySQL-compatible SQL script including database creation,
   * table definitions, views, and database modifications.
   */
  public void generateMySQL(final DatabaseSchema schema, final IFileSystemAccess2 fsa) {
    String _name = schema.getName();
    String _plus = (_name + "_mysql.sql");
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("CREATE DATABASE IF NOT EXISTS ");
    String _name_1 = schema.getName();
    _builder.append(_name_1);
    _builder.append(" ");
    _builder.newLineIfNotEmpty();
    _builder.append("CHARACTER SET utf8mb4 ");
    _builder.newLine();
    _builder.append("COLLATE utf8mb4_unicode_ci;");
    _builder.newLine();
    _builder.append("USE ");
    String _name_2 = schema.getName();
    _builder.append(_name_2);
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("SET FOREIGN_KEY_CHECKS=0;");
    _builder.newLine();
    _builder.append("SET SQL_MODE = \"NO_AUTO_VALUE_ON_ZERO\";");
    _builder.newLine();
    _builder.newLine();
    {
      Iterable<Table> _filter = Iterables.<Table>filter(schema.getElements(), Table.class);
      for(final Table table : _filter) {
        CharSequence _generateMySQLTable = this.generateMySQLTable(table, schema);
        _builder.append(_generateMySQLTable);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.newLine();
    {
      Iterable<View> _filter_1 = Iterables.<View>filter(schema.getElements(), View.class);
      for(final View view : _filter_1) {
        CharSequence _generateMySQLView = this.generateMySQLView(view);
        _builder.append(_generateMySQLView);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.newLine();
    {
      Iterable<TableAlter> _filter_2 = Iterables.<TableAlter>filter(schema.getElements(), TableAlter.class);
      for(final TableAlter alter : _filter_2) {
        CharSequence _generateMySQLAlter = this.generateMySQLAlter(alter);
        _builder.append(_generateMySQLAlter);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      Iterable<DropCommand> _filter_3 = Iterables.<DropCommand>filter(schema.getElements(), DropCommand.class);
      for(final DropCommand command : _filter_3) {
        CharSequence _generateMySQLDropCommand = this.generateMySQLDropCommand(command);
        _builder.append(_generateMySQLDropCommand);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.newLine();
    _builder.append("SET FOREIGN_KEY_CHECKS=1;");
    _builder.newLine();
    fsa.generateFile(_plus, _builder);
  }

  /**
   * Creates MySQL table definition with columns, constraints, and engine settings.
   */
  public CharSequence generateMySQLTable(final Table table, final DatabaseSchema schema) {
    CharSequence _xblockexpression = null;
    {
      this.addAuditColumnsToMySQLTable(table, schema);
      StringConcatenation _builder = new StringConcatenation();
      _builder.append("DROP TABLE IF EXISTS ");
      String _name = table.getName();
      _builder.append(_name);
      _builder.append(";");
      _builder.newLineIfNotEmpty();
      _builder.append("        ");
      _builder.append("CREATE TABLE ");
      String _name_1 = table.getName();
      _builder.append(_name_1, "        ");
      _builder.append(" (");
      _builder.newLineIfNotEmpty();
      {
        EList<Column> _columns = table.getColumns();
        boolean _hasElements = false;
        for(final Column column : _columns) {
          if (!_hasElements) {
            _hasElements = true;
          } else {
            _builder.appendImmediate(",", "            ");
          }
          _builder.append("            ");
          CharSequence _generateMySQLColumn = this.generateMySQLColumn(column);
          _builder.append(_generateMySQLColumn, "            ");
          _builder.newLineIfNotEmpty();
        }
      }
      _builder.append("            ");
      {
        boolean _isEmpty = table.getConstraints().isEmpty();
        boolean _not = (!_isEmpty);
        if (_not) {
          _builder.append(",");
          _builder.newLineIfNotEmpty();
          {
            EList<TableConstraint> _constraints = table.getConstraints();
            boolean _hasElements_1 = false;
            for(final TableConstraint constraint : _constraints) {
              if (!_hasElements_1) {
                _hasElements_1 = true;
              } else {
                _builder.appendImmediate(",", "                ");
              }
              _builder.append("            ");
              _builder.append("    ");
              CharSequence _generateMySQLConstraint = this.generateMySQLConstraint(constraint);
              _builder.append(_generateMySQLConstraint, "                ");
              _builder.newLineIfNotEmpty();
            }
          }
        }
      }
      _builder.append("        ");
      _builder.append(") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;");
      _builder.newLine();
      _xblockexpression = _builder;
    }
    return _xblockexpression;
  }

  /**
   * Generates column definition for MySQL tables.
   */
  public CharSequence generateMySQLColumn(final Column column) {
    StringConcatenation _builder = new StringConcatenation();
    String _name = column.getName();
    _builder.append(_name);
    _builder.append(" ");
    CharSequence _mySQLDataType = this.getMySQLDataType(column);
    _builder.append(_mySQLDataType);
    _builder.append(" ");
    String _mySQLConstraints = this.getMySQLConstraints(column);
    _builder.append(_mySQLConstraints);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  /**
   * Maps schema data types to MySQL-specific data types.
   */
  public CharSequence getMySQLDataType(final Column column) {
    CharSequence _xifexpression = null;
    DataType _type = column.getType();
    if ((_type instanceof SimpleType)) {
      String _switchResult = null;
      DataType _type_1 = column.getType();
      String _type_2 = ((SimpleType) _type_1).getType();
      if (_type_2 != null) {
        switch (_type_2) {
          case "INTEGER":
            _switchResult = "INT";
            break;
          case "BOOL":
            _switchResult = "TINYINT(1)";
            break;
          case "DATE":
            _switchResult = "DATE";
            break;
          case "TIMESTAMP":
            _switchResult = "TIMESTAMP";
            break;
          case "TEXT":
            _switchResult = "LONGTEXT";
            break;
          default:
            _switchResult = "VARCHAR(255)";
            break;
        }
      } else {
        _switchResult = "VARCHAR(255)";
      }
      _xifexpression = _switchResult;
    } else {
      CharSequence _xifexpression_1 = null;
      DataType _type_3 = column.getType();
      if ((_type_3 instanceof SizedType)) {
        CharSequence _xblockexpression = null;
        {
          DataType _type_4 = column.getType();
          final SizedType sizedType = ((SizedType) _type_4);
          CharSequence _switchResult_1 = null;
          String _type_5 = sizedType.getType();
          if (_type_5 != null) {
            switch (_type_5) {
              case "VARCHAR":
                StringConcatenation _builder = new StringConcatenation();
                _builder.append("VARCHAR(");
                int _size = sizedType.getSize();
                _builder.append(_size);
                _builder.append(")");
                _switchResult_1 = _builder;
                break;
              case "DECIMAL":
                StringConcatenation _builder_1 = new StringConcatenation();
                _builder_1.append("DECIMAL(");
                int _precision = sizedType.getPrecision();
                _builder_1.append(_precision);
                _builder_1.append(",");
                int _scale = sizedType.getScale();
                _builder_1.append(_scale);
                _builder_1.append(")");
                _switchResult_1 = _builder_1;
                break;
            }
          }
          _xblockexpression = _switchResult_1;
        }
        _xifexpression_1 = _xblockexpression;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  /**
   * Generates MySQL column constraints (NULL, AUTO_INCREMENT, DEFAULT).
   */
  public String getMySQLConstraints(final Column column) {
    final ArrayList<Object> constraints = CollectionLiterals.<Object>newArrayList();
    EList<ColumnConstraint> _constraints = column.getConstraints();
    for (final ColumnConstraint constraint : _constraints) {
      {
        String _notNull = constraint.getNotNull();
        boolean _tripleNotEquals = (_notNull != null);
        if (_tripleNotEquals) {
          constraints.add("NOT NULL");
        }
        String _autoIncrement = constraint.getAutoIncrement();
        boolean _tripleNotEquals_1 = (_autoIncrement != null);
        if (_tripleNotEquals_1) {
          constraints.add("AUTO_INCREMENT");
        }
        String _default = constraint.getDefault();
        boolean _tripleNotEquals_2 = (_default != null);
        if (_tripleNotEquals_2) {
          final String defaultValue = constraint.getValue();
          if ((defaultValue instanceof String)) {
            StringConcatenation _builder = new StringConcatenation();
            _builder.append("DEFAULT \'");
            _builder.append(defaultValue);
            _builder.append("\' ");
            constraints.add(_builder.toString());
          } else {
            StringConcatenation _builder_1 = new StringConcatenation();
            _builder_1.append("DEFAULT ");
            _builder_1.append(defaultValue);
            constraints.add(_builder_1.toString());
          }
        }
      }
    }
    return IterableExtensions.join(constraints, " ");
  }

  /**
   * Generates table constraints (PRIMARY KEY, FOREIGN KEY, UNIQUE).
   */
  public CharSequence generateMySQLConstraint(final TableConstraint constraint) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((constraint instanceof PrimaryKey)) {
        _builder.append("PRIMARY KEY (");
        String _name = ((PrimaryKey)constraint).getColumn().getName();
        _builder.append(_name);
        _builder.append(")");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((constraint instanceof ForeignKey)) {
        _builder.append("CONSTRAINT FK_");
        EObject _eContainer = ((ForeignKey)constraint).getColumn().eContainer();
        String _name_1 = ((Table) _eContainer).getName();
        _builder.append(_name_1);
        _builder.append("_");
        String _name_2 = ((ForeignKey)constraint).getColumn().getName();
        _builder.append(_name_2);
        _builder.append(" ");
        _builder.newLineIfNotEmpty();
        _builder.append("FOREIGN KEY (");
        String _name_3 = ((ForeignKey)constraint).getColumn().getName();
        _builder.append(_name_3);
        _builder.append(") ");
        _builder.newLineIfNotEmpty();
        _builder.append("REFERENCES ");
        String _name_4 = ((ForeignKey)constraint).getTable().getName();
        _builder.append(_name_4);
        _builder.append(" (");
        String _name_5 = ((ForeignKey)constraint).getRefColumn().getName();
        _builder.append(_name_5);
        _builder.append(")");
        _builder.newLineIfNotEmpty();
        {
          ReferentialAction _onDelete = ((ForeignKey)constraint).getOnDelete();
          boolean _tripleNotEquals = (_onDelete != null);
          if (_tripleNotEquals) {
            _builder.append("ON DELETE ");
            String _string = ((ForeignKey)constraint).getOnDelete().toString();
            _builder.append(_string);
          }
        }
        _builder.newLineIfNotEmpty();
        {
          ReferentialAction _onUpdate = ((ForeignKey)constraint).getOnUpdate();
          boolean _tripleNotEquals_1 = (_onUpdate != null);
          if (_tripleNotEquals_1) {
            _builder.append("ON UPDATE ");
            String _string_1 = ((ForeignKey)constraint).getOnUpdate().toString();
            _builder.append(_string_1);
          }
        }
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((constraint instanceof UniqueConstraint)) {
        _builder.append("CONSTRAINT UQ_");
        EObject _eContainer_1 = ((UniqueConstraint)constraint).getColumn().eContainer();
        String _name_6 = ((Table) _eContainer_1).getName();
        _builder.append(_name_6);
        _builder.append("_");
        String _name_7 = ((UniqueConstraint)constraint).getColumn().getName();
        _builder.append(_name_7);
        _builder.append(" ");
        _builder.newLineIfNotEmpty();
        _builder.append("UNIQUE (");
        String _name_8 = ((UniqueConstraint)constraint).getColumn().getName();
        _builder.append(_name_8);
        _builder.append(")");
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  /**
   * Creates view definitions with materialized view support.
   */
  public CharSequence generateMySQLView(final View view) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP VIEW IF EXISTS ");
    String _name = view.getName();
    _builder.append(_name);
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    _builder.append("CREATE");
    {
      YesNo _isMaterialized = view.getIsMaterialized();
      boolean _equals = Objects.equals(_isMaterialized, YesNo.YES);
      if (_equals) {
        _builder.append(" MATERIALIZED");
      }
    }
    _builder.append(" VIEW ");
    String _name_1 = view.getName();
    _builder.append(_name_1);
    _builder.append(" AS ");
    String _query = view.getQuery();
    _builder.append(_query);
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  /**
   * Handles table alterations for MySQL.
   */
  public CharSequence generateMySQLAlter(final TableAlter alter) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("ALTER TABLE ");
    String _name = alter.getTable().getName();
    _builder.append(_name);
    _builder.newLineIfNotEmpty();
    {
      EList<TableModification> _modifications = alter.getModifications();
      boolean _hasElements = false;
      for(final TableModification mod : _modifications) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "");
        }
        CharSequence _dispatch_generateMySQLTableModification = this.dispatch_generateMySQLTableModification(mod);
        _builder.append(_dispatch_generateMySQLTableModification);
        _builder.newLineIfNotEmpty();
        _builder.append("        ");
      }
    }
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateMySQLTableModification(final RenameColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("CHANGE COLUMN ");
    String _oldName = mod.getOldName();
    _builder.append(_oldName);
    _builder.append(" ");
    String _newName = mod.getNewName();
    _builder.append(_newName);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateMySQLTableModification(final AddColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("ADD COLUMN ");
    String _name = mod.getColumn().getName();
    _builder.append(_name);
    _builder.append(" ");
    CharSequence _mySQLDataType = this.getMySQLDataType(mod.getColumn());
    _builder.append(_mySQLDataType);
    _builder.append(" ");
    String _mySQLConstraints = this.getMySQLConstraints(mod.getColumn());
    _builder.append(_mySQLConstraints);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateMySQLTableModification(final DropColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP COLUMN ");
    String _name = mod.getName();
    _builder.append(_name);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateMySQLTableModification(final ModifyColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("MODIFY COLUMN ");
    String _name = mod.getColumn().getName();
    _builder.append(_name);
    _builder.append(" ");
    CharSequence _mySQLDataType = this.getMySQLDataType(mod.getColumn());
    _builder.append(_mySQLDataType);
    _builder.append(" ");
    String _mySQLConstraints = this.getMySQLConstraints(mod.getColumn());
    _builder.append(_mySQLConstraints);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generateMySQLConstraintName(final TableConstraint constraint) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((constraint instanceof PrimaryKey)) {
        _builder.append("PK_");
        EObject _eContainer = ((PrimaryKey)constraint).getColumn().eContainer();
        String _name = ((Table) _eContainer).getName();
        _builder.append(_name);
        _builder.newLineIfNotEmpty();
      } else {
        if ((constraint instanceof ForeignKey)) {
          _builder.append("FK_");
          EObject _eContainer_1 = ((ForeignKey)constraint).getColumn().eContainer();
          String _name_1 = ((Table) _eContainer_1).getName();
          _builder.append(_name_1);
          _builder.append("_");
          String _name_2 = ((ForeignKey)constraint).getColumn().getName();
          _builder.append(_name_2);
          _builder.newLineIfNotEmpty();
        } else {
          if ((constraint instanceof UniqueConstraint)) {
            _builder.append("UQ_");
            EObject _eContainer_2 = ((UniqueConstraint)constraint).getColumn().eContainer();
            String _name_3 = ((Table) _eContainer_2).getName();
            _builder.append(_name_3);
            _builder.append("_");
            String _name_4 = ((UniqueConstraint)constraint).getColumn().getName();
            _builder.append(_name_4);
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    return _builder;
  }

  /**
   * Generates table drop commands with CASCADE/RESTRICT options.
   */
  public CharSequence generateMySQLDropCommand(final DropCommand command) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((command instanceof DropTableCommand)) {
        _builder.append("DROP TABLE ");
        {
          DropMode _dropMode = ((DropTableCommand)command).getDropMode();
          boolean _equals = Objects.equals(_dropMode, DropMode.RESTRICT);
          if (_equals) {
            _builder.append("IF EXISTS ");
          }
        }
        _builder.newLineIfNotEmpty();
        _builder.append("`");
        String _name = ((DropTableCommand)command).getTable().getName();
        _builder.append(_name);
        _builder.append("` ");
        {
          DropMode _dropMode_1 = ((DropTableCommand)command).getDropMode();
          boolean _equals_1 = Objects.equals(_dropMode_1, DropMode.CASCADE);
          if (_equals_1) {
            _builder.append("CASCADE");
          }
        }
        _builder.append(";");
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  /**
   * Generates PostgreSQL-compatible SQL script with schema creation.
   */
  public void generatePostgreSQL(final DatabaseSchema schema, final IFileSystemAccess2 fsa) {
    String _name = schema.getName();
    String _plus = (_name + "_postgresql.sql");
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP SCHEMA IF EXISTS \"");
    String _name_1 = schema.getName();
    _builder.append(_name_1);
    _builder.append("\" CASCADE;");
    _builder.newLineIfNotEmpty();
    _builder.append("CREATE SCHEMA \"");
    String _name_2 = schema.getName();
    _builder.append(_name_2);
    _builder.append("\";");
    _builder.newLineIfNotEmpty();
    _builder.append("SET search_path TO \"");
    String _name_3 = schema.getName();
    _builder.append(_name_3);
    _builder.append("\";");
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    {
      Iterable<Table> _filter = Iterables.<Table>filter(schema.getElements(), Table.class);
      for(final Table table : _filter) {
        CharSequence _generatePostgreSQLTable = this.generatePostgreSQLTable(table);
        _builder.append(_generatePostgreSQLTable);
      }
    }
    _builder.newLineIfNotEmpty();
    {
      Iterable<View> _filter_1 = Iterables.<View>filter(schema.getElements(), View.class);
      for(final View view : _filter_1) {
        CharSequence _generatePostgreSQLView = this.generatePostgreSQLView(view);
        _builder.append(_generatePostgreSQLView);
      }
    }
    _builder.newLineIfNotEmpty();
    {
      Iterable<Sequence> _filter_2 = Iterables.<Sequence>filter(schema.getElements(), Sequence.class);
      for(final Sequence sequence : _filter_2) {
        CharSequence _generatePostgreSQLSequence = this.generatePostgreSQLSequence(sequence);
        _builder.append(_generatePostgreSQLSequence);
      }
    }
    _builder.newLineIfNotEmpty();
    {
      Iterable<Trigger> _filter_3 = Iterables.<Trigger>filter(schema.getElements(), Trigger.class);
      for(final Trigger trigger : _filter_3) {
        CharSequence _generatePostgreSQLTrigger = this.generatePostgreSQLTrigger(trigger);
        _builder.append(_generatePostgreSQLTrigger);
      }
    }
    _builder.newLineIfNotEmpty();
    {
      Iterable<StoredProcedure> _filter_4 = Iterables.<StoredProcedure>filter(schema.getElements(), StoredProcedure.class);
      for(final StoredProcedure procedure : _filter_4) {
        CharSequence _generatePostgreSQLStoredProcedure = this.generatePostgreSQLStoredProcedure(procedure);
        _builder.append(_generatePostgreSQLStoredProcedure);
      }
    }
    _builder.newLineIfNotEmpty();
    {
      Iterable<TableAlter> _filter_5 = Iterables.<TableAlter>filter(schema.getElements(), TableAlter.class);
      for(final TableAlter alter : _filter_5) {
        CharSequence _generatePostgreSQLAlter = this.generatePostgreSQLAlter(alter);
        _builder.append(_generatePostgreSQLAlter);
      }
    }
    _builder.newLineIfNotEmpty();
    {
      Iterable<DropCommand> _filter_6 = Iterables.<DropCommand>filter(schema.getElements(), DropCommand.class);
      for(final DropCommand command : _filter_6) {
        CharSequence _generatePostgreSQLDropCommand = this.generatePostgreSQLDropCommand(command);
        _builder.append(_generatePostgreSQLDropCommand);
      }
    }
    _builder.newLineIfNotEmpty();
    fsa.generateFile(_plus, _builder);
  }

  public CharSequence generatePostgreSQLAlter(final TableAlter alter) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("-- Altering table ");
    String _name = alter.getTable().getName();
    _builder.append(_name);
    _builder.newLineIfNotEmpty();
    {
      EList<TableModification> _modifications = alter.getModifications();
      boolean _hasElements = false;
      for(final TableModification mod : _modifications) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(";", "");
        }
        _builder.append("ALTER TABLE \"");
        String _name_1 = alter.getTable().getName();
        _builder.append(_name_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        CharSequence _dispatch_generatePostgreSQLTableModification = this.dispatch_generatePostgreSQLTableModification(mod);
        _builder.append(_dispatch_generatePostgreSQLTableModification);
        _builder.newLineIfNotEmpty();
        _builder.append("        ");
      }
    }
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generatePostgreSQLColumn(final Column column) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("\"");
    String _name = column.getName();
    _builder.append(_name);
    _builder.append("\" ");
    CharSequence _postgreSQLDataType = this.getPostgreSQLDataType(column);
    _builder.append(_postgreSQLDataType);
    _builder.append(" ");
    String _postgreSQLConstraints = this.getPostgreSQLConstraints(column);
    _builder.append(_postgreSQLConstraints);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence getPostgreSQLDataType(final Column column) {
    CharSequence _xblockexpression = null;
    {
      final Function1<ColumnConstraint, Boolean> _function = (ColumnConstraint it) -> {
        String _autoIncrement = it.getAutoIncrement();
        return Boolean.valueOf((_autoIncrement != null));
      };
      boolean _exists = IterableExtensions.<ColumnConstraint>exists(column.getConstraints(), _function);
      if (_exists) {
        return "SERIAL";
      }
      CharSequence _xifexpression = null;
      DataType _type = column.getType();
      if ((_type instanceof SimpleType)) {
        String _switchResult = null;
        DataType _type_1 = column.getType();
        String _type_2 = ((SimpleType) _type_1).getType();
        if (_type_2 != null) {
          switch (_type_2) {
            case "INTEGER":
              _switchResult = "INTEGER";
              break;
            case "BOOL":
              _switchResult = "BOOLEAN";
              break;
            case "DATE":
              _switchResult = "DATE";
              break;
            case "TIMESTAMP":
              _switchResult = "TIMESTAMP";
              break;
            case "TEXT":
              _switchResult = "TEXT";
              break;
            default:
              _switchResult = "VARCHAR(255)";
              break;
          }
        } else {
          _switchResult = "VARCHAR(255)";
        }
        _xifexpression = _switchResult;
      } else {
        CharSequence _xifexpression_1 = null;
        DataType _type_3 = column.getType();
        if ((_type_3 instanceof SizedType)) {
          CharSequence _xblockexpression_1 = null;
          {
            DataType _type_4 = column.getType();
            final SizedType sizedType = ((SizedType) _type_4);
            CharSequence _switchResult_1 = null;
            String _type_5 = sizedType.getType();
            if (_type_5 != null) {
              switch (_type_5) {
                case "VARCHAR":
                  StringConcatenation _builder = new StringConcatenation();
                  _builder.append("VARCHAR(");
                  int _size = sizedType.getSize();
                  _builder.append(_size);
                  _builder.append(")");
                  _switchResult_1 = _builder;
                  break;
                case "DECIMAL":
                  StringConcatenation _builder_1 = new StringConcatenation();
                  _builder_1.append("NUMERIC(");
                  int _precision = sizedType.getPrecision();
                  _builder_1.append(_precision);
                  _builder_1.append(",");
                  int _scale = sizedType.getScale();
                  _builder_1.append(_scale);
                  _builder_1.append(")");
                  _switchResult_1 = _builder_1;
                  break;
              }
            }
            _xblockexpression_1 = _switchResult_1;
          }
          _xifexpression_1 = _xblockexpression_1;
        }
        _xifexpression = _xifexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public String getPostgreSQLConstraints(final Column column) {
    final ArrayList<Object> constraints = CollectionLiterals.<Object>newArrayList();
    EList<ColumnConstraint> _constraints = column.getConstraints();
    for (final ColumnConstraint constraint : _constraints) {
      {
        String _notNull = constraint.getNotNull();
        boolean _tripleNotEquals = (_notNull != null);
        if (_tripleNotEquals) {
          constraints.add("NOT NULL");
        }
        String _default = constraint.getDefault();
        boolean _tripleNotEquals_1 = (_default != null);
        if (_tripleNotEquals_1) {
          String _value = constraint.getValue();
          if ((_value instanceof String)) {
            StringConcatenation _builder = new StringConcatenation();
            _builder.append("DEFAULT \'");
            String _value_1 = constraint.getValue();
            _builder.append(_value_1);
            _builder.append("\' ");
            constraints.add(_builder.toString());
          } else {
            StringConcatenation _builder_1 = new StringConcatenation();
            _builder_1.append("DEFAULT ");
            String _value_2 = constraint.getValue();
            _builder_1.append(_value_2);
            constraints.add(_builder_1.toString());
          }
        }
      }
    }
    return IterableExtensions.join(constraints, " ");
  }

  public CharSequence generatePostgreSQLConstraint(final TableConstraint constraint) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((constraint instanceof PrimaryKey)) {
        _builder.append("CONSTRAINT \"PK_");
        EObject _eContainer = ((PrimaryKey)constraint).getColumn().eContainer();
        String _name = ((Table) _eContainer).getName();
        _builder.append(_name);
        _builder.append("\" PRIMARY KEY (\"");
        String _name_1 = ((PrimaryKey)constraint).getColumn().getName();
        _builder.append(_name_1);
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((constraint instanceof ForeignKey)) {
        _builder.append("CONSTRAINT \"FK_");
        EObject _eContainer_1 = ((ForeignKey)constraint).getColumn().eContainer();
        String _name_2 = ((Table) _eContainer_1).getName();
        _builder.append(_name_2);
        _builder.append("_");
        String _name_3 = ((ForeignKey)constraint).getColumn().getName();
        _builder.append(_name_3);
        _builder.append("\" ");
        _builder.newLineIfNotEmpty();
        _builder.append("FOREIGN KEY (\"");
        String _name_4 = ((ForeignKey)constraint).getColumn().getName();
        _builder.append(_name_4);
        _builder.append("\") ");
        _builder.newLineIfNotEmpty();
        _builder.append("REFERENCES \"");
        String _name_5 = ((ForeignKey)constraint).getTable().getName();
        _builder.append(_name_5);
        _builder.append("\" (\"");
        String _name_6 = ((ForeignKey)constraint).getRefColumn().getName();
        _builder.append(_name_6);
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
        {
          ReferentialAction _onDelete = ((ForeignKey)constraint).getOnDelete();
          boolean _tripleNotEquals = (_onDelete != null);
          if (_tripleNotEquals) {
            _builder.append("ON DELETE ");
            ReferentialAction _onDelete_1 = ((ForeignKey)constraint).getOnDelete();
            _builder.append(_onDelete_1);
          }
        }
        _builder.newLineIfNotEmpty();
        {
          ReferentialAction _onUpdate = ((ForeignKey)constraint).getOnUpdate();
          boolean _tripleNotEquals_1 = (_onUpdate != null);
          if (_tripleNotEquals_1) {
            _builder.append("ON UPDATE ");
            ReferentialAction _onUpdate_1 = ((ForeignKey)constraint).getOnUpdate();
            _builder.append(_onUpdate_1);
          }
        }
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((constraint instanceof UniqueConstraint)) {
        _builder.append("CONSTRAINT \"UQ_");
        EObject _eContainer_2 = ((UniqueConstraint)constraint).getColumn().eContainer();
        String _name_7 = ((Table) _eContainer_2).getName();
        _builder.append(_name_7);
        _builder.append("_");
        String _name_8 = ((UniqueConstraint)constraint).getColumn().getName();
        _builder.append(_name_8);
        _builder.append("\" ");
        _builder.newLineIfNotEmpty();
        _builder.append("UNIQUE (\"");
        String _name_9 = ((UniqueConstraint)constraint).getColumn().getName();
        _builder.append(_name_9);
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  public CharSequence generatePostgreSQLView(final View view) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP VIEW IF EXISTS \"");
    String _name = view.getName();
    _builder.append(_name);
    _builder.append("\" CASCADE;");
    _builder.newLineIfNotEmpty();
    _builder.append("CREATE");
    {
      YesNo _isMaterialized = view.getIsMaterialized();
      boolean _equals = Objects.equals(_isMaterialized, YesNo.YES);
      if (_equals) {
        _builder.append(" MATERIALIZED");
      }
    }
    _builder.append(" VIEW \"");
    String _name_1 = view.getName();
    _builder.append(_name_1);
    _builder.append("\" AS ");
    String _query = view.getQuery();
    _builder.append(_query);
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generatePostgreSQLSequence(final Sequence sequence) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("CREATE SEQUENCE \"");
    String _name = sequence.getName();
    _builder.append(_name);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("START WITH ");
    int _start = sequence.getStart();
    _builder.append(_start);
    _builder.newLineIfNotEmpty();
    _builder.append("INCREMENT BY ");
    int _increment = sequence.getIncrement();
    _builder.append(_increment);
    _builder.newLineIfNotEmpty();
    {
      YesNo _cycleEnabled = sequence.getCycleEnabled();
      boolean _equals = Objects.equals(_cycleEnabled, YesNo.YES);
      if (_equals) {
        _builder.append("CYCLE");
      }
    }
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generatePostgreSQLTrigger(final Trigger trigger) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("CREATE OR REPLACE FUNCTION \"");
    String _name = trigger.getName();
    _builder.append(_name);
    _builder.append("_function\"()");
    _builder.newLineIfNotEmpty();
    _builder.append("RETURNS TRIGGER AS $$");
    _builder.newLine();
    _builder.append("BEGIN");
    _builder.newLine();
    _builder.append("    ");
    String _action = trigger.getAction();
    _builder.append(_action, "    ");
    _builder.newLineIfNotEmpty();
    _builder.append("    ");
    _builder.append("RETURN NEW;");
    _builder.newLine();
    _builder.append("END;");
    _builder.newLine();
    _builder.append("$$ LANGUAGE plpgsql;");
    _builder.newLine();
    _builder.newLine();
    _builder.append("DROP TRIGGER IF EXISTS \"");
    String _name_1 = trigger.getName();
    _builder.append(_name_1);
    _builder.append("\" ON \"");
    String _name_2 = trigger.getTable().getName();
    _builder.append(_name_2);
    _builder.append("\";");
    _builder.newLineIfNotEmpty();
    _builder.append("CREATE TRIGGER \"");
    String _name_3 = trigger.getName();
    _builder.append(_name_3);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    TriggerTiming _timing = trigger.getTiming();
    _builder.append(_timing);
    _builder.append(" ");
    TriggerEvent _event = trigger.getEvent();
    _builder.append(_event);
    _builder.newLineIfNotEmpty();
    _builder.append("ON \"");
    String _name_4 = trigger.getTable().getName();
    _builder.append(_name_4);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("FOR EACH ROW");
    _builder.newLine();
    _builder.append("EXECUTE FUNCTION \"");
    String _name_5 = trigger.getName();
    _builder.append(_name_5);
    _builder.append("_function\"();");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generatePostgreSQLStoredProcedure(final StoredProcedure procedure) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("CREATE OR REPLACE PROCEDURE \"");
    String _name = procedure.getName();
    _builder.append(_name);
    _builder.append("\"(");
    _builder.newLineIfNotEmpty();
    {
      EList<ProcedureParameter> _parameters = procedure.getParameters();
      boolean _hasElements = false;
      for(final ProcedureParameter param : _parameters) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        String _name_1 = param.getName();
        _builder.append(_name_1, "    ");
        _builder.append(" ");
        String _type = param.getType();
        _builder.append(_type, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append(")");
    _builder.newLine();
    _builder.append("LANGUAGE ");
    String _language = procedure.getLanguage();
    _builder.append(_language);
    _builder.newLineIfNotEmpty();
    _builder.append("AS $$");
    _builder.newLine();
    _builder.append("    ");
    String _body = procedure.getBody();
    _builder.append(_body, "    ");
    _builder.newLineIfNotEmpty();
    _builder.append("$$;");
    _builder.newLine();
    return _builder;
  }

  protected CharSequence _dispatch_generatePostgreSQLTableModification(final AddColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("ADD COLUMN \"");
    String _name = mod.getColumn().getName();
    _builder.append(_name);
    _builder.append("\" ");
    CharSequence _postgreSQLDataType = this.getPostgreSQLDataType(mod.getColumn());
    _builder.append(_postgreSQLDataType);
    _builder.append(" ");
    String _postgreSQLConstraints = this.getPostgreSQLConstraints(mod.getColumn());
    _builder.append(_postgreSQLConstraints);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generatePostgreSQLTableModification(final DropColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP COLUMN \"");
    String _name = mod.getName();
    _builder.append(_name);
    _builder.append("\" CASCADE");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generatePostgreSQLTableModification(final ModifyColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("-- PostgreSQL handles column modifications as separate commands");
    _builder.newLine();
    _builder.append("ALTER COLUMN \"");
    String _name = mod.getColumn().getName();
    _builder.append(_name);
    _builder.append("\" TYPE ");
    CharSequence _postgreSQLDataType = this.getPostgreSQLDataType(mod.getColumn());
    _builder.append(_postgreSQLDataType);
    _builder.append(",");
    _builder.newLineIfNotEmpty();
    _builder.append("ALTER COLUMN \"");
    String _name_1 = mod.getColumn().getName();
    _builder.append(_name_1);
    _builder.append("\" ");
    {
      final Function1<ColumnConstraint, Boolean> _function = (ColumnConstraint it) -> {
        String _notNull = it.getNotNull();
        return Boolean.valueOf((_notNull != null));
      };
      boolean _exists = IterableExtensions.<ColumnConstraint>exists(mod.getColumn().getConstraints(), _function);
      if (_exists) {
        _builder.append("SET NOT NULL");
      } else {
        _builder.append("DROP NOT NULL");
      }
    }
    _builder.newLineIfNotEmpty();
    {
      final Function1<ColumnConstraint, Boolean> _function_1 = (ColumnConstraint it) -> {
        String _default = it.getDefault();
        return Boolean.valueOf((_default != null));
      };
      boolean _exists_1 = IterableExtensions.<ColumnConstraint>exists(mod.getColumn().getConstraints(), _function_1);
      if (_exists_1) {
        _builder.append(",");
        _builder.newLineIfNotEmpty();
        _builder.append("ALTER COLUMN \"");
        String _name_2 = mod.getColumn().getName();
        _builder.append(_name_2);
        _builder.append("\" SET DEFAULT ");
        final Function1<ColumnConstraint, Boolean> _function_2 = (ColumnConstraint it) -> {
          String _default = it.getDefault();
          return Boolean.valueOf((_default != null));
        };
        String _value = IterableExtensions.<ColumnConstraint>findFirst(mod.getColumn().getConstraints(), _function_2).getValue();
        _builder.append(_value);
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  protected CharSequence _dispatch_generatePostgreSQLTableModification(final RenameColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("RENAME COLUMN \"");
    String _oldName = mod.getOldName();
    _builder.append(_oldName);
    _builder.append("\" TO \"");
    String _newName = mod.getNewName();
    _builder.append(_newName);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generatePostgreSQLTable(final Table table) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP TABLE IF EXISTS \"");
    String _name = table.getName();
    _builder.append(_name);
    _builder.append("\" CASCADE;");
    _builder.newLineIfNotEmpty();
    _builder.append("CREATE TABLE \"");
    String _name_1 = table.getName();
    _builder.append(_name_1);
    _builder.append("\" (");
    _builder.newLineIfNotEmpty();
    {
      EList<Column> _columns = table.getColumns();
      boolean _hasElements = false;
      for(final Column column : _columns) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        CharSequence _generatePostgreSQLColumn = this.generatePostgreSQLColumn(column);
        _builder.append(_generatePostgreSQLColumn, "    ");
        _builder.newLineIfNotEmpty();
        _builder.append("        ");
      }
    }
    {
      boolean _isEmpty = table.getConstraints().isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        _builder.append(",");
        _builder.newLineIfNotEmpty();
        {
          EList<TableConstraint> _constraints = table.getConstraints();
          boolean _hasElements_1 = false;
          for(final TableConstraint constraint : _constraints) {
            if (!_hasElements_1) {
              _hasElements_1 = true;
            } else {
              _builder.appendImmediate(",", "        ");
            }
            _builder.append("    ");
            _builder.append("    ");
            CharSequence _generatePostgreSQLConstraint = this.generatePostgreSQLConstraint(constraint);
            _builder.append(_generatePostgreSQLConstraint, "        ");
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    _builder.append(");");
    _builder.newLine();
    return _builder;
  }

  public CharSequence generatePostgreSQLDropCommand(final DropCommand command) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((command instanceof DropTableCommand)) {
        _builder.append("DROP TABLE IF EXISTS \"");
        String _name = ((DropTableCommand)command).getTable().getName();
        _builder.append(_name);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        {
          DropMode _dropMode = ((DropTableCommand)command).getDropMode();
          boolean _tripleNotEquals = (_dropMode != null);
          if (_tripleNotEquals) {
            String _string = ((DropTableCommand)command).getDropMode().toString();
            _builder.append(_string);
          }
        }
        _builder.append(";");
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  public void generateOracle(final DatabaseSchema schema, final IFileSystemAccess2 fsa) {
    String _name = schema.getName();
    String _plus = (_name + "_oracle.sql");
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("ALTER SESSION SET \"_ORACLE_SCRIPT\"=true;");
    _builder.newLine();
    _builder.newLine();
    {
      Iterable<Table> _filter = Iterables.<Table>filter(schema.getElements(), Table.class);
      for(final Table table : _filter) {
        CharSequence _generateOracleTable = this.generateOracleTable(table);
        _builder.append(_generateOracleTable);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      Iterable<View> _filter_1 = Iterables.<View>filter(schema.getElements(), View.class);
      for(final View view : _filter_1) {
        CharSequence _generateOracleView = this.generateOracleView(view);
        _builder.append(_generateOracleView);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      Iterable<Trigger> _filter_2 = Iterables.<Trigger>filter(schema.getElements(), Trigger.class);
      for(final Trigger trigger : _filter_2) {
        CharSequence _generateOracleTrigger = this.generateOracleTrigger(trigger);
        _builder.append(_generateOracleTrigger);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      Iterable<StoredProcedure> _filter_3 = Iterables.<StoredProcedure>filter(schema.getElements(), StoredProcedure.class);
      for(final StoredProcedure procedure : _filter_3) {
        CharSequence _generateOracleProcedure = this.generateOracleProcedure(procedure);
        _builder.append(_generateOracleProcedure);
        _builder.newLineIfNotEmpty();
      }
    }
    {
      Iterable<TableAlter> _filter_4 = Iterables.<TableAlter>filter(schema.getElements(), TableAlter.class);
      for(final TableAlter alter : _filter_4) {
        CharSequence _generateOracleAlter = this.generateOracleAlter(alter);
        _builder.append(_generateOracleAlter);
        _builder.newLineIfNotEmpty();
        _builder.append("   ");
      }
    }
    _builder.append("*");
    _builder.newLineIfNotEmpty();
    {
      Iterable<DropCommand> _filter_5 = Iterables.<DropCommand>filter(schema.getElements(), DropCommand.class);
      for(final DropCommand command : _filter_5) {
        CharSequence _generateOracleDropCommand = this.generateOracleDropCommand(command);
        _builder.append(_generateOracleDropCommand);
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.newLine();
    fsa.generateFile(_plus, _builder);
  }

  public CharSequence generateOracleTable(final Table table) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP TABLE \"");
    String _name = table.getName();
    _builder.append(_name);
    _builder.append("\" CASCADE CONSTRAINTS;");
    _builder.newLineIfNotEmpty();
    _builder.append("CREATE TABLE \"");
    String _name_1 = table.getName();
    _builder.append(_name_1);
    _builder.append("\" (");
    _builder.newLineIfNotEmpty();
    {
      EList<Column> _columns = table.getColumns();
      boolean _hasElements = false;
      for(final Column column : _columns) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        _builder.append("\"");
        String _name_2 = column.getName();
        _builder.append(_name_2, "    ");
        _builder.append("\" ");
        CharSequence _oracleDataType = this.getOracleDataType(column);
        _builder.append(_oracleDataType, "    ");
        _builder.append(" ");
        String _oracleConstraints = this.getOracleConstraints(column);
        _builder.append(_oracleConstraints, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append("    ");
    {
      boolean _isEmpty = table.getConstraints().isEmpty();
      boolean _not = (!_isEmpty);
      if (_not) {
        _builder.append(",");
        _builder.newLineIfNotEmpty();
        {
          EList<TableConstraint> _constraints = table.getConstraints();
          boolean _hasElements_1 = false;
          for(final TableConstraint constraint : _constraints) {
            if (!_hasElements_1) {
              _hasElements_1 = true;
            } else {
              _builder.appendImmediate(",", "        ");
            }
            _builder.append("    ");
            _builder.append("    ");
            CharSequence _generateOracleConstraint = this.generateOracleConstraint(constraint);
            _builder.append(_generateOracleConstraint, "        ");
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    _builder.append(");");
    _builder.newLine();
    CharSequence _generateOracleSequences = this.generateOracleSequences(table);
    _builder.append(_generateOracleSequences);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generateOracleAlter(final TableAlter alter) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("-- Modifying table ");
    String _name = alter.getTable().getName();
    _builder.append(_name);
    _builder.newLineIfNotEmpty();
    {
      EList<TableModification> _modifications = alter.getModifications();
      boolean _hasElements = false;
      for(final TableModification mod : _modifications) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(";", "");
        }
        _builder.append("ALTER TABLE \"");
        String _name_1 = alter.getTable().getName();
        _builder.append(_name_1);
        _builder.append("\"");
        _builder.newLineIfNotEmpty();
        CharSequence _dispatch_generateOracleTableModification = this.dispatch_generateOracleTableModification(mod);
        _builder.append(_dispatch_generateOracleTableModification);
        _builder.newLineIfNotEmpty();
        _builder.append("    ");
      }
    }
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateOracleTableModification(final AddColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("ADD (\"");
    String _name = mod.getColumn().getName();
    _builder.append(_name);
    _builder.append("\" ");
    CharSequence _oracleDataType = this.getOracleDataType(mod.getColumn());
    _builder.append(_oracleDataType);
    _builder.append(" ");
    String _oracleConstraints = this.getOracleConstraints(mod.getColumn());
    _builder.append(_oracleConstraints);
    _builder.append(")");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateOracleTableModification(final DropColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP COLUMN \"");
    String _name = mod.getName();
    _builder.append(_name);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateOracleTableModification(final ModifyColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("MODIFY (\"");
    String _name = mod.getColumn().getName();
    _builder.append(_name);
    _builder.append("\" ");
    CharSequence _oracleDataType = this.getOracleDataType(mod.getColumn());
    _builder.append(_oracleDataType);
    _builder.append(" ");
    String _oracleConstraints = this.getOracleConstraints(mod.getColumn());
    _builder.append(_oracleConstraints);
    _builder.append(")");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  protected CharSequence _dispatch_generateOracleTableModification(final RenameColumnModification mod) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("RENAME COLUMN \"");
    String _oldName = mod.getOldName();
    _builder.append(_oldName);
    _builder.append("\" TO \"");
    String _newName = mod.getNewName();
    _builder.append(_newName);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence getOracleDataType(final Column column) {
    CharSequence _xifexpression = null;
    DataType _type = column.getType();
    if ((_type instanceof SimpleType)) {
      String _switchResult = null;
      DataType _type_1 = column.getType();
      String _type_2 = ((SimpleType) _type_1).getType();
      if (_type_2 != null) {
        switch (_type_2) {
          case "INTEGER":
            _switchResult = "NUMBER(10)";
            break;
          case "BOOL":
            _switchResult = "NUMBER(1)";
            break;
          case "DATE":
            _switchResult = "DATE";
            break;
          case "TIMESTAMP":
            _switchResult = "TIMESTAMP";
            break;
          case "TEXT":
            _switchResult = "CLOB";
            break;
          default:
            _switchResult = "VARCHAR2(255)";
            break;
        }
      } else {
        _switchResult = "VARCHAR2(255)";
      }
      _xifexpression = _switchResult;
    } else {
      CharSequence _xifexpression_1 = null;
      DataType _type_3 = column.getType();
      if ((_type_3 instanceof SizedType)) {
        CharSequence _xblockexpression = null;
        {
          DataType _type_4 = column.getType();
          final SizedType sizedType = ((SizedType) _type_4);
          CharSequence _switchResult_1 = null;
          String _type_5 = sizedType.getType();
          if (_type_5 != null) {
            switch (_type_5) {
              case "VARCHAR":
                StringConcatenation _builder = new StringConcatenation();
                _builder.append("VARCHAR2(");
                int _size = sizedType.getSize();
                _builder.append(_size);
                _builder.append(")");
                _switchResult_1 = _builder;
                break;
              case "DECIMAL":
                StringConcatenation _builder_1 = new StringConcatenation();
                _builder_1.append("NUMBER(");
                int _precision = sizedType.getPrecision();
                _builder_1.append(_precision);
                _builder_1.append(", ");
                int _scale = sizedType.getScale();
                _builder_1.append(_scale);
                _builder_1.append(")");
                _switchResult_1 = _builder_1;
                break;
            }
          }
          _xblockexpression = _switchResult_1;
        }
        _xifexpression_1 = _xblockexpression;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  public String getOracleConstraints(final Column column) {
    final ArrayList<Object> constraints = CollectionLiterals.<Object>newArrayList();
    EList<ColumnConstraint> _constraints = column.getConstraints();
    for (final ColumnConstraint constraint : _constraints) {
      {
        String _notNull = constraint.getNotNull();
        boolean _tripleNotEquals = (_notNull != null);
        if (_tripleNotEquals) {
          constraints.add("NOT NULL");
        }
        String _default = constraint.getDefault();
        boolean _tripleNotEquals_1 = (_default != null);
        if (_tripleNotEquals_1) {
          String _value = constraint.getValue();
          if ((_value instanceof String)) {
            StringConcatenation _builder = new StringConcatenation();
            _builder.append("DEFAULT \'");
            String _value_1 = constraint.getValue();
            _builder.append(_value_1);
            _builder.append("\' ");
            constraints.add(_builder.toString());
          } else {
            StringConcatenation _builder_1 = new StringConcatenation();
            _builder_1.append("DEFAULT ");
            String _value_2 = constraint.getValue();
            _builder_1.append(_value_2);
            constraints.add(_builder_1.toString());
          }
        }
      }
    }
    return IterableExtensions.join(constraints, " ");
  }

  public CharSequence generateOracleConstraint(final TableConstraint constraint) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((constraint instanceof PrimaryKey)) {
        _builder.append("CONSTRAINT \"PK_");
        EObject _eContainer = ((PrimaryKey)constraint).getColumn().eContainer();
        String _name = ((Table) _eContainer).getName();
        _builder.append(_name);
        _builder.append("\" PRIMARY KEY (\"");
        String _name_1 = ((PrimaryKey)constraint).getColumn().getName();
        _builder.append(_name_1);
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((constraint instanceof ForeignKey)) {
        _builder.append("CONSTRAINT \"FK_");
        EObject _eContainer_1 = ((ForeignKey)constraint).getColumn().eContainer();
        String _name_2 = ((Table) _eContainer_1).getName();
        _builder.append(_name_2);
        _builder.append("_");
        String _name_3 = ((ForeignKey)constraint).getColumn().getName();
        _builder.append(_name_3);
        _builder.append("\" ");
        _builder.newLineIfNotEmpty();
        _builder.append("FOREIGN KEY (\"");
        String _name_4 = ((ForeignKey)constraint).getColumn().getName();
        _builder.append(_name_4);
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
        _builder.append("REFERENCES \"");
        String _name_5 = ((ForeignKey)constraint).getTable().getName();
        _builder.append(_name_5);
        _builder.append("\" (\"");
        String _name_6 = ((ForeignKey)constraint).getRefColumn().getName();
        _builder.append(_name_6);
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
        {
          ReferentialAction _onDelete = ((ForeignKey)constraint).getOnDelete();
          boolean _tripleNotEquals = (_onDelete != null);
          if (_tripleNotEquals) {
            _builder.append("ON DELETE ");
            ReferentialAction _onDelete_1 = ((ForeignKey)constraint).getOnDelete();
            _builder.append(_onDelete_1);
          }
        }
        _builder.newLineIfNotEmpty();
      }
    }
    {
      if ((constraint instanceof UniqueConstraint)) {
        _builder.append("CONSTRAINT \"UQ_");
        EObject _eContainer_2 = ((UniqueConstraint)constraint).getColumn().eContainer();
        String _name_7 = ((Table) _eContainer_2).getName();
        _builder.append(_name_7);
        _builder.append("_");
        String _name_8 = ((UniqueConstraint)constraint).getColumn().getName();
        _builder.append(_name_8);
        _builder.append("\" ");
        _builder.newLineIfNotEmpty();
        _builder.append("UNIQUE (\"");
        String _name_9 = ((UniqueConstraint)constraint).getColumn().getName();
        _builder.append(_name_9);
        _builder.append("\")");
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  public CharSequence generateOracleSequences(final Table table) {
    StringConcatenation _builder = new StringConcatenation();
    {
      EList<Column> _columns = table.getColumns();
      for(final Column column : _columns) {
        {
          final Function1<ColumnConstraint, Boolean> _function = (ColumnConstraint it) -> {
            String _autoIncrement = it.getAutoIncrement();
            return Boolean.valueOf((_autoIncrement != null));
          };
          boolean _exists = IterableExtensions.<ColumnConstraint>exists(column.getConstraints(), _function);
          if (_exists) {
            _builder.append("CREATE SEQUENCE \"SEQ_");
            String _name = table.getName();
            _builder.append(_name);
            _builder.append("_");
            String _name_1 = column.getName();
            _builder.append(_name_1);
            _builder.append("\"");
            _builder.newLineIfNotEmpty();
            _builder.append("START WITH 1");
            _builder.newLine();
            _builder.append("INCREMENT BY 1");
            _builder.newLine();
            _builder.append("NOCACHE");
            _builder.newLine();
            _builder.append("NOCYCLE;");
            _builder.newLine();
            _builder.newLine();
            _builder.append("CREATE OR REPLACE TRIGGER \"TRG_");
            String _name_2 = table.getName();
            _builder.append(_name_2);
            _builder.append("_");
            String _name_3 = column.getName();
            _builder.append(_name_3);
            _builder.append("\"");
            _builder.newLineIfNotEmpty();
            _builder.append("BEFORE INSERT ON \"");
            String _name_4 = table.getName();
            _builder.append(_name_4);
            _builder.append("\"");
            _builder.newLineIfNotEmpty();
            _builder.append("FOR EACH ROW");
            _builder.newLine();
            _builder.append("BEGIN");
            _builder.newLine();
            _builder.append("    ");
            _builder.append("IF :NEW.\"");
            String _name_5 = column.getName();
            _builder.append(_name_5, "    ");
            _builder.append("\" IS NULL THEN");
            _builder.newLineIfNotEmpty();
            _builder.append("        ");
            _builder.append(":NEW.\"");
            String _name_6 = column.getName();
            _builder.append(_name_6, "        ");
            _builder.append("\" := \"SEQ_");
            String _name_7 = table.getName();
            _builder.append(_name_7, "        ");
            _builder.append("_");
            String _name_8 = column.getName();
            _builder.append(_name_8, "        ");
            _builder.append("\".NEXTVAL;");
            _builder.newLineIfNotEmpty();
            _builder.append("    ");
            _builder.append("END IF;");
            _builder.newLine();
            _builder.append("END;");
            _builder.newLine();
            _builder.append("/");
            _builder.newLine();
          }
        }
      }
    }
    return _builder;
  }

  public CharSequence generateOracleView(final View view) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("DROP VIEW \"");
    String _name = view.getName();
    _builder.append(_name);
    _builder.append("\";");
    _builder.newLineIfNotEmpty();
    _builder.append("CREATE");
    {
      YesNo _isMaterialized = view.getIsMaterialized();
      boolean _equals = Objects.equals(_isMaterialized, YesNo.YES);
      if (_equals) {
        _builder.append(" MATERIALIZED");
      }
    }
    _builder.append(" VIEW \"");
    String _name_1 = view.getName();
    _builder.append(_name_1);
    _builder.append("\" AS");
    _builder.newLineIfNotEmpty();
    String _query = view.getQuery();
    _builder.append(_query);
    _builder.append(";");
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generateOracleTrigger(final Trigger trigger) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("CREATE OR REPLACE TRIGGER \"");
    String _name = trigger.getName();
    _builder.append(_name);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    TriggerTiming _timing = trigger.getTiming();
    _builder.append(_timing);
    _builder.append(" ");
    TriggerEvent _event = trigger.getEvent();
    _builder.append(_event);
    _builder.append(" ON \"");
    String _name_1 = trigger.getTable().getName();
    _builder.append(_name_1);
    _builder.append("\"");
    _builder.newLineIfNotEmpty();
    _builder.append("FOR EACH ROW");
    _builder.newLine();
    _builder.append("BEGIN");
    _builder.newLine();
    _builder.append("    ");
    String _action = trigger.getAction();
    _builder.append(_action, "    ");
    _builder.newLineIfNotEmpty();
    _builder.append("END;");
    _builder.newLine();
    _builder.append("/");
    _builder.newLine();
    return _builder;
  }

  public CharSequence generateOracleProcedure(final StoredProcedure procedure) {
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("CREATE OR REPLACE PROCEDURE \"");
    String _name = procedure.getName();
    _builder.append(_name);
    _builder.append("\"(");
    _builder.newLineIfNotEmpty();
    {
      EList<ProcedureParameter> _parameters = procedure.getParameters();
      boolean _hasElements = false;
      for(final ProcedureParameter param : _parameters) {
        if (!_hasElements) {
          _hasElements = true;
        } else {
          _builder.appendImmediate(",", "    ");
        }
        _builder.append("    ");
        String _name_1 = param.getName();
        _builder.append(_name_1, "    ");
        _builder.append(" IN ");
        String _type = param.getType();
        _builder.append(_type, "    ");
        _builder.newLineIfNotEmpty();
      }
    }
    _builder.append(") AS");
    _builder.newLine();
    _builder.append("BEGIN");
    _builder.newLine();
    _builder.append("    ");
    String _body = procedure.getBody();
    _builder.append(_body, "    ");
    _builder.newLineIfNotEmpty();
    _builder.append("END;");
    _builder.newLine();
    _builder.append("/");
    _builder.newLine();
    return _builder;
  }

  public CharSequence generateOracleDropCommand(final DropCommand command) {
    StringConcatenation _builder = new StringConcatenation();
    {
      if ((command instanceof DropTableCommand)) {
        _builder.append("DROP TABLE \"");
        String _name = ((DropTableCommand)command).getTable().getName();
        _builder.append(_name);
        _builder.append("\" ");
        _builder.newLineIfNotEmpty();
        {
          DropMode _dropMode = ((DropTableCommand)command).getDropMode();
          boolean _equals = Objects.equals(_dropMode, DropMode.CASCADE);
          if (_equals) {
            _builder.append("CASCADE CONSTRAINTS");
          }
        }
        _builder.append(";");
        _builder.newLineIfNotEmpty();
      }
    }
    return _builder;
  }

  public void generateDocs(final DatabaseSchema schema, final IFileSystemAccess2 fsa) {
    String _name = schema.getName();
    String _plus = (_name + "_documentation.md");
    StringConcatenation _builder = new StringConcatenation();
    _builder.append("# Database Schema Documentation: ");
    String _name_1 = schema.getName();
    _builder.append(_name_1);
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.append("## Schema Diagram");
    _builder.newLine();
    _builder.newLine();
    CharSequence _generateASCIISchema = this.generateASCIISchema(schema);
    _builder.append(_generateASCIISchema);
    _builder.newLineIfNotEmpty();
    _builder.newLine();
    _builder.newLine();
    _builder.append("## Schema relationships");
    _builder.newLine();
    CharSequence _generateRelationshipsDescription = this.generateRelationshipsDescription(schema);
    _builder.append(_generateRelationshipsDescription);
    _builder.newLineIfNotEmpty();
    fsa.generateFile(_plus, _builder);
  }

  public CharSequence generateASCIISchema(final DatabaseSchema schema) {
    StringConcatenation _builder = new StringConcatenation();
    final List<Table> tables = IterableExtensions.<Table>toList(Iterables.<Table>filter(schema.getElements(), Table.class));
    _builder.newLineIfNotEmpty();
    CharSequence _generateTablesWithRelations = this.generateTablesWithRelations(tables);
    _builder.append(_generateTablesWithRelations);
    _builder.newLineIfNotEmpty();
    return _builder;
  }

  public CharSequence generateRelationshipsDescription(final DatabaseSchema schema) {
    StringConcatenation _builder = new StringConcatenation();
    {
      Iterable<Table> _filter = Iterables.<Table>filter(schema.getElements(), Table.class);
      for(final Table table : _filter) {
        {
          Iterable<ForeignKey> _filter_1 = Iterables.<ForeignKey>filter(table.getConstraints(), ForeignKey.class);
          for(final ForeignKey constraint : _filter_1) {
            String _name = table.getName();
            _builder.append(_name);
            _builder.append(" ───[FK: ");
            String _name_1 = constraint.getColumn().getName();
            _builder.append(_name_1);
            _builder.append("]──→ ");
            String _name_2 = constraint.getTable().getName();
            _builder.append(_name_2);
            _builder.append(" (references ");
            String _name_3 = constraint.getRefColumn().getName();
            _builder.append(_name_3);
            _builder.append(")");
            _builder.newLineIfNotEmpty();
          }
        }
      }
    }
    return _builder;
  }

  public CharSequence generateTablesWithRelations(final List<Table> tables) {
    StringConcatenation _builder = new StringConcatenation();
    {
      for(final Table table : tables) {
        _builder.append("╔════════════════════════╗");
        _builder.newLine();
        _builder.append("║     ");
        String _padCenter = this.padCenter(table.getName(), 14);
        _builder.append(_padCenter);
        _builder.append("     ║");
        _builder.newLineIfNotEmpty();
        _builder.append("╠════════════════════════╣");
        _builder.newLine();
        {
          EList<Column> _columns = table.getColumns();
          for(final Column column : _columns) {
            _builder.append("║ ");
            String _generateColumnDef = this.generateColumnDef(column);
            _builder.append(_generateColumnDef);
            _builder.append(" ║");
            String _generateRelationLine = this.generateRelationLine(table, column, tables);
            _builder.append(_generateRelationLine);
            _builder.newLineIfNotEmpty();
          }
        }
        _builder.append("╚════════════════════════╝");
        _builder.newLine();
        _builder.newLine();
      }
    }
    return _builder;
  }

  public String generateColumnDef(final Column column) {
    String _xblockexpression = null;
    {
      String _xifexpression = null;
      boolean _isPrimaryKey = this.isPrimaryKey(column);
      if (_isPrimaryKey) {
        _xifexpression = "PK ";
      } else {
        String _xifexpression_1 = null;
        boolean _isForeignKey = this.isForeignKey(column);
        if (_isForeignKey) {
          _xifexpression_1 = "FK ";
        } else {
          _xifexpression_1 = "   ";
        }
        _xifexpression = _xifexpression_1;
      }
      final String prefix = _xifexpression;
      String _name = column.getName();
      String _plus = (prefix + _name);
      String _plus_1 = (_plus + ": ");
      CharSequence _mermaidDataType = this.getMermaidDataType(column.getType());
      _xblockexpression = this.padRight((_plus_1 + _mermaidDataType), 20);
    }
    return _xblockexpression;
  }

  public CharSequence getMermaidDataType(final DataType type) {
    CharSequence _xifexpression = null;
    if ((type instanceof SimpleType)) {
      String _switchResult = null;
      String _type = ((SimpleType)type).getType();
      if (_type != null) {
        switch (_type) {
          case "INTEGER":
            _switchResult = "integer";
            break;
          case "BOOL":
            _switchResult = "boolean";
            break;
          case "DATE":
            _switchResult = "date";
            break;
          case "TIMESTAMP":
            _switchResult = "timestamp";
            break;
          case "TEXT":
            _switchResult = "text";
            break;
          default:
            _switchResult = "varchar(255)";
            break;
        }
      } else {
        _switchResult = "varchar(255)";
      }
      _xifexpression = _switchResult;
    } else {
      CharSequence _xifexpression_1 = null;
      if ((type instanceof SizedType)) {
        CharSequence _switchResult_1 = null;
        String _type_1 = ((SizedType)type).getType();
        if (_type_1 != null) {
          switch (_type_1) {
            case "VARCHAR":
              StringConcatenation _builder = new StringConcatenation();
              _builder.append("varchar(");
              int _size = ((SizedType) type).getSize();
              _builder.append(_size);
              _builder.append(")");
              _switchResult_1 = _builder;
              break;
            case "DECIMAL":
              StringConcatenation _builder_1 = new StringConcatenation();
              _builder_1.append("decimal(");
              int _precision = ((SizedType) type).getPrecision();
              _builder_1.append(_precision);
              _builder_1.append(",");
              int _scale = ((SizedType) type).getScale();
              _builder_1.append(_scale);
              _builder_1.append(")");
              _switchResult_1 = _builder_1;
              break;
            default:
              _switchResult_1 = "varchar(255)";
              break;
          }
        } else {
          _switchResult_1 = "varchar(255)";
        }
        _xifexpression_1 = _switchResult_1;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  public String generateRelationLine(final Table table, final Column column, final List<Table> tables) {
    String _xblockexpression = null;
    {
      final StringBuilder sb = new StringBuilder();
      boolean _isForeignKey = this.isForeignKey(column);
      if (_isForeignKey) {
        final ForeignKey fk = this.getForeignKey(table, column);
        if ((fk != null)) {
          final Table targetTable = fk.getTable();
          final int targetIndex = tables.indexOf(targetTable);
          final int currentIndex = tables.indexOf(table);
          if ((targetIndex < currentIndex)) {
            if ((targetIndex == (currentIndex - 1))) {
              sb.append("");
            }
          }
        }
      }
      _xblockexpression = sb.toString();
    }
    return _xblockexpression;
  }

  public ForeignKey getForeignKey(final Table table, final Column column) {
    final Function1<ForeignKey, Boolean> _function = (ForeignKey it) -> {
      Column _column = it.getColumn();
      return Boolean.valueOf(Objects.equals(_column, column));
    };
    return IterableExtensions.<ForeignKey>findFirst(Iterables.<ForeignKey>filter(table.getConstraints(), ForeignKey.class), _function);
  }

  public String padCenter(final String str, final int width) {
    int _length = str.length();
    final int padding = (width - _length);
    final int leftPad = (padding / 2);
    final int rightPad = (padding - leftPad);
    String _repeat = " ".repeat(leftPad);
    String _plus = (_repeat + str);
    String _repeat_1 = " ".repeat(rightPad);
    return (_plus + _repeat_1);
  }

  public String padRight(final String str, final int width) {
    int _length = str.length();
    final int padding = (width - _length);
    String _xifexpression = null;
    if ((padding > 0)) {
      String _repeat = " ".repeat(padding);
      _xifexpression = (str + _repeat);
    } else {
      _xifexpression = str;
    }
    return _xifexpression;
  }

  public boolean isPrimaryKey(final Column column) {
    boolean _xblockexpression = false;
    {
      EObject _eContainer = column.eContainer();
      final Table table = ((Table) _eContainer);
      final Function1<TableConstraint, Boolean> _function = (TableConstraint c) -> {
        return Boolean.valueOf(((c instanceof PrimaryKey) && Objects.equals(((PrimaryKey) c).getColumn(), column)));
      };
      _xblockexpression = IterableExtensions.<TableConstraint>exists(table.getConstraints(), _function);
    }
    return _xblockexpression;
  }

  public boolean isForeignKey(final Column column) {
    boolean _xblockexpression = false;
    {
      EObject _eContainer = column.eContainer();
      final Table table = ((Table) _eContainer);
      final Function1<TableConstraint, Boolean> _function = (TableConstraint c) -> {
        return Boolean.valueOf(((c instanceof ForeignKey) && Objects.equals(((ForeignKey) c).getColumn(), column)));
      };
      _xblockexpression = IterableExtensions.<TableConstraint>exists(table.getConstraints(), _function);
    }
    return _xblockexpression;
  }

  public boolean addAuditColumnsToMySQLTable(final Table table, final DatabaseSchema schema) {
    boolean _xblockexpression = false;
    {
      final Function1<SchemaPattern, Boolean> _function = (SchemaPattern it) -> {
        return Boolean.valueOf((Objects.equals(it.getType(), PatternType.AUDIT) && 
          it.getTables().contains(table)));
      };
      final Iterable<SchemaPattern> auditPatterns = IterableExtensions.<SchemaPattern>filter(schema.getPatterns(), _function);
      boolean _xifexpression = false;
      boolean _isEmpty = IterableExtensions.isEmpty(auditPatterns);
      boolean _not = (!_isEmpty);
      if (_not) {
        boolean _xblockexpression_1 = false;
        {
          final ArrayList<Column> auditColumns = CollectionLiterals.<Column>newArrayList(
            this.createColumn("created_at", "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", table), 
            this.createColumn("created_by", "VARCHAR(100) DEFAULT NULL", table), 
            this.createColumn("updated_at", "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP", table), 
            this.createColumn("updated_by", "VARCHAR(100) DEFAULT NULL", table));
          _xblockexpression_1 = table.getColumns().addAll(auditColumns);
        }
        _xifexpression = _xblockexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public boolean addAuditColumnsToPostgreSQLTable(final Table table, final DatabaseSchema schema) {
    boolean _xblockexpression = false;
    {
      final Function1<SchemaPattern, Boolean> _function = (SchemaPattern it) -> {
        return Boolean.valueOf((Objects.equals(it.getType(), PatternType.AUDIT) && 
          it.getTables().contains(table)));
      };
      final Iterable<SchemaPattern> auditPatterns = IterableExtensions.<SchemaPattern>filter(schema.getPatterns(), _function);
      boolean _xifexpression = false;
      boolean _isEmpty = IterableExtensions.isEmpty(auditPatterns);
      boolean _not = (!_isEmpty);
      if (_not) {
        boolean _xblockexpression_1 = false;
        {
          final ArrayList<Column> auditColumns = CollectionLiterals.<Column>newArrayList(
            this.createColumn("created_at", "TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP", table), 
            this.createColumn("created_by", "VARCHAR(100) DEFAULT NULL", table), 
            this.createColumn("updated_at", "TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP", table), 
            this.createColumn("updated_by", "VARCHAR(100) DEFAULT NULL", table));
          _xblockexpression_1 = table.getColumns().addAll(auditColumns);
        }
        _xifexpression = _xblockexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public boolean addAuditColumnsToOracleTable(final Table table, final DatabaseSchema schema) {
    boolean _xblockexpression = false;
    {
      final Function1<SchemaPattern, Boolean> _function = (SchemaPattern it) -> {
        return Boolean.valueOf((Objects.equals(it.getType(), PatternType.AUDIT) && 
          it.getTables().contains(table)));
      };
      final Iterable<SchemaPattern> auditPatterns = IterableExtensions.<SchemaPattern>filter(schema.getPatterns(), _function);
      boolean _xifexpression = false;
      boolean _isEmpty = IterableExtensions.isEmpty(auditPatterns);
      boolean _not = (!_isEmpty);
      if (_not) {
        boolean _xblockexpression_1 = false;
        {
          final ArrayList<Column> auditColumns = CollectionLiterals.<Column>newArrayList(
            this.createColumn("created_at", "TIMESTAMP DEFAULT SYSTIMESTAMP", table), 
            this.createColumn("created_by", "VARCHAR2(100) DEFAULT NULL", table), 
            this.createColumn("updated_at", "TIMESTAMP DEFAULT SYSTIMESTAMP", table), 
            this.createColumn("updated_by", "VARCHAR2(100) DEFAULT NULL", table));
          _xblockexpression_1 = table.getColumns().addAll(auditColumns);
        }
        _xifexpression = _xblockexpression_1;
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  public Column createColumn(final String name, final String type, final Table table) {
    final Column column = DbschemaFactory.eINSTANCE.createColumn();
    column.setName(name);
    final SimpleType simpleType = DbschemaFactory.eINSTANCE.createSimpleType();
    simpleType.setType("TEXT");
    if ((type.startsWith("VARCHAR") || type.startsWith("VARCHAR2"))) {
      final SizedType sizedType = DbschemaFactory.eINSTANCE.createSizedType();
      sizedType.setType("VARCHAR");
      sizedType.setSize(Integer.parseInt(type.replaceAll("\\D", "")));
      column.setType(sizedType);
    } else {
      boolean _contains = type.contains("TIMESTAMP");
      if (_contains) {
        final SimpleType simpleTimestampType = DbschemaFactory.eINSTANCE.createSimpleType();
        simpleTimestampType.setType("TIMESTAMP");
        column.setType(simpleTimestampType);
      }
    }
    boolean _contains_1 = type.contains("DEFAULT NULL");
    if (_contains_1) {
      final ColumnConstraint defaultConstraint = DbschemaFactory.eINSTANCE.createColumnConstraint();
      defaultConstraint.setDefault("NULL");
      column.getConstraints().add(defaultConstraint);
    }
    return column;
  }

  @XbaseGenerated
  public CharSequence dispatch_generateMySQLTableModification(final TableModification mod) {
    if (mod instanceof AddColumnModification) {
      return _dispatch_generateMySQLTableModification((AddColumnModification)mod);
    } else if (mod instanceof DropColumnModification) {
      return _dispatch_generateMySQLTableModification((DropColumnModification)mod);
    } else if (mod instanceof ModifyColumnModification) {
      return _dispatch_generateMySQLTableModification((ModifyColumnModification)mod);
    } else if (mod instanceof RenameColumnModification) {
      return _dispatch_generateMySQLTableModification((RenameColumnModification)mod);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(mod).toString());
    }
  }

  @XbaseGenerated
  public CharSequence dispatch_generatePostgreSQLTableModification(final TableModification mod) {
    if (mod instanceof AddColumnModification) {
      return _dispatch_generatePostgreSQLTableModification((AddColumnModification)mod);
    } else if (mod instanceof DropColumnModification) {
      return _dispatch_generatePostgreSQLTableModification((DropColumnModification)mod);
    } else if (mod instanceof ModifyColumnModification) {
      return _dispatch_generatePostgreSQLTableModification((ModifyColumnModification)mod);
    } else if (mod instanceof RenameColumnModification) {
      return _dispatch_generatePostgreSQLTableModification((RenameColumnModification)mod);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(mod).toString());
    }
  }

  @XbaseGenerated
  public CharSequence dispatch_generateOracleTableModification(final TableModification mod) {
    if (mod instanceof AddColumnModification) {
      return _dispatch_generateOracleTableModification((AddColumnModification)mod);
    } else if (mod instanceof DropColumnModification) {
      return _dispatch_generateOracleTableModification((DropColumnModification)mod);
    } else if (mod instanceof ModifyColumnModification) {
      return _dispatch_generateOracleTableModification((ModifyColumnModification)mod);
    } else if (mod instanceof RenameColumnModification) {
      return _dispatch_generateOracleTableModification((RenameColumnModification)mod);
    } else {
      throw new IllegalArgumentException("Unhandled parameter types: " +
        Arrays.<Object>asList(mod).toString());
    }
  }
}
