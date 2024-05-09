class outer{
    class inner1{
        void show()
        {
            System.out.println("this is inner1 class");
        }
    }
    static class inner2{
        void display()
        {
            System.out.println("this is inner2 class");
        }
    }
}

/**
 * staticclass
 */
public class staticclass {

    public static void main(String[] args) {
        outer obj=new outer();
        outer.inner1 obj1=obj.new inner1();
        obj1.show();
        outer.inner2 obj2=new outer.inner2();
        obj2.display();
    }
}