import java.io.FileOutputStream;
import java.io.OutputStream;

public class output {
    public static void main(String[] args) {
        String data="this is a line of text inside file";
        try{
            OutputStream out=new FileOutputStream("./info.txt");
            byte[] databytes=data.getBytes();
            out.write(databytes);
            System.out.println("Data is written is to the file");
            out.close();

        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
