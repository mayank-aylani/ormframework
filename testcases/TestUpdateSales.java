import org.earlorithm.*;
import com.orm.framework.*;
import com.orm.exceptions.*;
import java.sql.*;
class TestUpdateSales
{
public static void main(String gg[])
{
try
{
Sales sales=new Sales(3,new java.sql.Date(126,9,30),new java.math.BigDecimal("2400.00"));
ORMFramework ormFramework;
ormFramework=ORMFramework.getInstance();
System.out.println(ormFramework);
ormFramework.update(sales);
System.out.println("sales updated");
}catch(ORMException ormException)
{
ormException.printStackTrace();
//System.out.println(ormException);
}
}
}