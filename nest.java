class outer{
    int age=9;
    void display()
    {
        System.out.println("enter display name");
    }
    class inner{
        int marks=54;
        int ram;
       
        void show()
        {
          System.out.println("hello");
          System.out.println(age);
        }
    }
}

class nestatic{
    static class usb{
        int a=5;
        int b=4;
        void show()
        {
            System.out.println(a+b);
        }
    }
}



/**
 * nest
 */
public class nest {

    public static void main(String[] args) {
        // outer outobj=new outer();
        // outer.inner innobj=outobj.new inner();
        // innobj.show();
        // System.out.println(innobj.marks);
        // innobj.ram=16;
        // System.out.println(innobj.ram);
        // outobj.display();
        nestatic.usb obj=new nestatic.usb();
        obj.show();
    }
}