package java_lld.OOPs;

import java.lang.reflect.Field;

/*
Reflection is the java's ability to inspect and interact with classes, methods, fields and constructors at runtime
*/
class Employee{
    private String name = "Vaibhav";
}
public class Reflection {
    public static void main(String[] args) throws Exception{
        Employee emp = new Employee();
        // System.out.println(emp.name); - This throws error because name is a private variable
        Field f = Employee.class.getDeclaredField("name");
        f.setAccessible(true);
        System.out.println(f.get(emp)); // Prints Vaibhav
        f.set(emp, "Gaurav");
        System.out.println(f.get(emp)); // Prints Gaurav, we can edit the private variable
    }
}
