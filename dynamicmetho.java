class A{
    void show()
    {
        System.out.println("hee");
    }
}
class B extends A{
    void show()
    {
        System.out.println("hee");
    }
}
class C extends B{
    void show()
    {
        System.out.println("hee");
    }
}

public class dynamicmetho {
    public static void main(String[] args) {
        A a=new A();
        B b=new B();
        C c=new C();
        A ref;
        ref=a;
        ref.show();
        B re;
        re=b;
        re.show();
        
        System.out.println("enter your game modee:");
    }
}
