/*package kalia;
public class Department
{
private int code;
public int getCode()
{
return 20;
}
}*/


import kalia.*;
import java.lang.reflect.*;
class eg260psp
{
public static void insert(Object obj)
{
try
{
Class c=obj.getClass();
System.out.println(c.getName());
String methodName="getCode";
Method method=c.getMethod(methodName); 
System.out.println(method.getReturnType().getName());
Object r=method.invoke(obj);
System.out.println(r.getClass().getName());
System.out.println(r);
}catch(Throwable t)
{
t.printStackTrace();
}
}
public static void main(String gg[])
{
Department department=new Department();
insert(department);
}
}