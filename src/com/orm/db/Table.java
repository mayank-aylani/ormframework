package com.orm.db;
import java.util.*;
public class Table
{
private String name;
private List<TableColumn> tableColumns;
private Map<String,String> foreignKeyNamesMap; 
private Map<String,ForeignKeyColumnMappings> foreignKeyColumnMappingsMap;
public void setName(String name)
{
this.name=name;
}
public void setForeignKeyNamesMap(Map<String,String> foreignKeyNamesMap)
{
this.foreignKeyNamesMap=foreignKeyNamesMap;
}
public void setForeignKeyColumnMappingsMap(Map<String,ForeignKeyColumnMappings> foreignKeyColumnMappingsMap)
{
this.foreignKeyColumnMappingsMap=foreignKeyColumnMappingsMap;
}
public Map<String,String> getForeignKeyNamesMap()
{
return this.foreignKeyNamesMap;
}
public Map<String,ForeignKeyColumnMappings> getForeignKeyColumnMappingsMap()
{
return this.foreignKeyColumnMappingsMap;
}
public String getName()
{
return this.name;
}
public void setTableColumns(List<TableColumn> tableColumns)
{
this.tableColumns=tableColumns;
}
public List<TableColumn> getTableColumns()
{
return this.tableColumns;
}
}

/*
Dumped idea

package com.orm.db;
import java.util.*;
public class Table
{
private String name;
private List<TableColumn> tableColumns;
private List<ForeignKey> foreignKeys;
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return this.name;
}
public void setTableColumns(List<TableColumn> tableColumns)
{
this.tableColumns=tableColumns;
}
public List<TableColumn> getTableColumns()
{
return this.tableColumns;
}
public void setForeignKeys(List<ForeignKey> foreignKeys)
{
this.foreignKeys=foreignKeys;
}
public List<ForeignKey> getForeignKeys()
{
return this.foreignKeys;
}
}*/
/*
package com.orm.db;
import java.util.*;
public class Table
{
private String name;
private List<TableColumn> tableColumns;
public void setName(String name)
{
this.name=name;
}
public String getName()
{
return this.name;
}
public void setTableColumns(List<TableColumn> tableColumns)
{
this.tableColumns=tableColumns;
}
public List<TableColumn> getTableColumns()
{
return this.tableColumns;
}
public void setForeignKeys(List<ForeignKey> foreignKeys)
{
this.foreignKeys=foreignKeys;
}
public List<ForeignKey> getForeignKeys()
{
return this.foreignKeys;
}
}*/

