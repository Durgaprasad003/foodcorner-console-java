
class show{
    public void shows(int a)
    {
        System.out.println(a);
    }
    public void shows(int a,int b)
    {
        System.out.println(b);
    }
    public void display(int ...args)
    {
        int result=0;
        for(int x:args)
        {
            result+=x;
        }
        System.out.println(result);
    }
}
public class overload {
    public static void main(String[] args) {
        show obj=new show();
    obj.shows(4,5);
    int age[]={3,4,5,6,7};
    obj.display(4,5,6,7,8);
   
    }
}
