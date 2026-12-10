package org.earlorithm;
import com.orm.annotation.*;
@Table(name="employee_project_mapping")
@CompositeKey(columns={"emp_id","project_code","technology_code"})
public class EmployeeProjectMapping implements java.io.Serializable,Comparable<EmployeeProjectMapping>
{
@NotNull
@ForeignKey(columnName="emp_id",parentColumnName="emp_id")
private Employee employee;

@NotNull
@ForeignKey(columnName="project_code",parentColumnName="code")
private Project project;

@NotNull
@ForeignKey(columnName="technology_code",parentColumnName="code")
private Technology technology;

@NotNull
@MaxLength(10)
@Column(name="start_date")
private java.sql.Date startDate;

@MaxLength(10)
@Column(name="end_date")
private java.sql.Date endDate;

public EmployeeProjectMapping()
{
this.employee=null;
this.project=null;
this.technology=null;
this.startDate=null;
this.endDate=null;
}
public EmployeeProjectMapping(Employee employee,Project project,Technology technology,java.sql.Date startDate,java.sql.Date endDate)
{
this.employee=employee;
this.project=project;
this.technology=technology;
this.startDate=startDate;
this.endDate=endDate;
}
public void setEmployee(Employee employee)
{
this.employee=employee;
}
public void setProject(Project project)
{
this.project=project;
}
public void setTechnology(Technology technology)
{
this.technology=technology;
}
public void setStartDate(java.sql.Date startDate)
{
this.startDate=startDate;
}
public void setEndDate(java.sql.Date endDate)
{
this.endDate=endDate;
}
public Employee getEmployee()
{
return this.employee;
}
public Project getProject()
{
return this.project;
}
public Technology getTechnology()
{
return this.technology;
}
public java.sql.Date getStartDate()
{
return this.startDate;
}
public java.sql.Date getEndDate()
{
return this.endDate;
}
public boolean equals(EmployeeProjectMapping employeeProjectMapping)
{
return this.employee.equals(employeeProjectMapping.employee) && this.project.equals(employeeProjectMapping.project) && this.technology.equals(employeeProjectMapping.technology);
}
public int compareTo(EmployeeProjectMapping employeeProjectMapping)
{
int ret;
ret=this.employee.compareTo(employeeProjectMapping.employee);
if(ret!=0) return ret;
ret=this.project.compareTo(employeeProjectMapping.project);
if(ret!=0) return ret;
ret=this.technology.compareTo(employeeProjectMapping.technology);
return ret;
}
public int hashCode()
{
return java.util.Objects.hash(this.employee,this.project,this.technology);
}
}
