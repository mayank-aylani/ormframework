import org.earlorithm.*;
import com.orm.framework.*;
import com.orm.exceptions.*;
class TestDelete
{
public static void main(String gg[])
{
try
{
ORMFramework ormFramework;
ormFramework=ORMFramework.getInstance(); 
// ormFramework.delete(Integer.parseInt(gg[0]),Department.class);
ormFramework.delete(Department.class,Integer.parseInt(gg[0]));
// how to to delete a row of EmployeeProjectMapping
/*
Department d=new Department();
d.setCode(3);
ormFramework.delete(d);
*/
System.out.println("Department deleted");
}catch(ORMException ormException)
{
ormException.printStackTrace();
//System.out.println(ormException);
}
}
}