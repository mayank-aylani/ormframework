import org.earlorithm.*;
import com.orm.framework.*;
import com.orm.exceptions.*;
class TestInsert
{
public static void main(String gg[])
{
try
{
Department d=new Department(gg[0]);
ORMFramework ormFramework;
ormFramework=ORMFramework.getInstance();
System.out.println(ormFramework);
ormFramework.insert(d); 
System.out.println("Department added with code as : "+d.getCode());
}catch(ORMException ormException)
{
ormException.printStackTrace();
//System.out.println(ormException);
}
}
}