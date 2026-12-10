import abcd.pqrst.*;
import com.orm.framework.*;
import com.orm.exceptions.*;
class TestInsert
{
public static void main(String gg[])
{
try
{
ORMFramework ormFramework;
ormFramework=ORMFramework.getInstance(); 
List<Object> list=ormFramework.select(Department.class)
Department department;
for(Object obj:list)
{
department=(Department)obj; 
System.out.println(department.getCode()+","+department.getName());
}
}catch(ORMException ormException)
{
ormException.printStackTrace();
//System.out.println(ormException);
}
}
}