class display
{
    void show()
    {
        System.out.println("hello");
    }
}
/**
 * reflec
 */
public class reflec {

    public static void main(String[] args) {
        display obj=new display();
        System.out.println(obj.getClass());
        Class obj1=obj.getClass();
        String name=obj1.getName();
        System.out.println(name);
    }
}