package org.earlorithm;
import com.orm.annotation.*;
@Table(name="sales")
@CompositeKey(columns={"ref_number","date_of_sales"})
public class Sales implements java.io.Serializable,Comparable<Sales>
{
@NotNull
@MaxLength(10)
@Column(name="ref_number")
private int refNumber;

@NotNull
@MaxLength(10)
@Column(name="date_of_sales")
private java.sql.Date dateOfSales;

@NotNull
@MaxLength(10)
@Precision(2)
@Column(name="amount")
private java.math.BigDecimal amount;

public Sales()
{
this.refNumber=0;
this.dateOfSales=null;
this.amount=new java.math.BigDecimal("0.0");
}
public Sales(int refNumber,java.sql.Date dateOfSales,java.math.BigDecimal amount)
{
this.refNumber=refNumber;
this.dateOfSales=dateOfSales;
this.amount=amount;
}
public void setRefNumber(int refNumber)
{
this.refNumber=refNumber;
}
public void setDateOfSales(java.sql.Date dateOfSales)
{
this.dateOfSales=dateOfSales;
}
public void setAmount(java.math.BigDecimal amount)
{
this.amount=amount;
}
public int getRefNumber()
{
return this.refNumber;
}
public java.sql.Date getDateOfSales()
{
return this.dateOfSales;
}
public java.math.BigDecimal getAmount()
{
return this.amount;
}
public boolean equals(Sales sales)
{
return this.refNumber==sales.refNumber && this.dateOfSales.equals(sales.dateOfSales);
}
public int compareTo(Sales sales)
{
int ret;
ret=this.refNumber-sales.refNumber;
if(ret!=0) return ret;
ret=this.dateOfSales.compareTo(sales.dateOfSales);
return ret;
}
public int hashCode()
{
return java.util.Objects.hash(this.refNumber,this.dateOfSales);
}
}
