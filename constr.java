class base{
    base()
    {
        System.out.println("this is constructor");
    }
    
}
class derive extends base{
    derive()
    {
        System.out.println("this is derive constructor");
    }
}

public class constr {
    public static void main(String[] args) {
        derive d=new derive();
        
    }
}
