class show{
    // custom class 
}
public class customclass {
    String name;
    customclass(){
        System.out.println("constructor");
         name="prasad";
      

    }
    public static void main(String[] args) {
        System.out.println("custom class");
        customclass obj=new customclass();
        System.out.println(obj.name);
    }
}
