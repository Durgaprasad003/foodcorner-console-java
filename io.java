import java.io.FileInputStream;
import java.io.InputStream;

public class io {
    public static void main(String[] args) {
        byte arra[]=new byte[100];
        try{
            InputStream input=new FileInputStream("./info.txt");
            // System.out.println(input.available());
            input.read(arra);
            String data=new String(arra);
            System.out.println("the data is "+data);
            String name="prasad";
            System.out.println(name.charAt(-1
            ));

            System.out.println("enter this is yur");
            System.out.println("onggg");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
