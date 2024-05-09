abstract class Sunstar {
    abstract void printInfo();
}
 
// Abstraction performed using extends
class Employee extends Sunstar {
    void printInfo()
    {
        String name = "avinash";
        int age = 21;
        float salary = 222.2F;
 
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
        System.out.println("this is an ");
        System.out.println("this is an an");
        System.out.println("this is an another interfac");
        
    }
}
 
// Base class
class interf {
    public static void main(String args[])
    {
        Sunstar s = new Employee();
        s.printInfo(); 
        s.printInfo();
        s.pri

    }
}

// So, Sunstar s = new Employee(); creates a reference variable s of type Sunstar pointing to an object of type Employee. This allows you to access the overridden printInfo() method of Employee through the reference variable s
