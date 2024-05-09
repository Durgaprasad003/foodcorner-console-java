import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;

public class buffere {
    public static void main(String[] args) {
     try{
        //    BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        //    String name=reader.readLine();
        //    System.out.println(name);
        //    int age=reader.read();The read() method reads a single character from the stream and returns it as an int.
        String name=System.console().readLine();
        System.out.println(name);
     }
     catch(Exception e)
     {

     }

    }
}
