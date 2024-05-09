import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class list {
    public static void main(String[] args) {
        List <String> obj=new ArrayList<>();
        List <String> obj1=new LinkedList<>();
        obj.add("hello");
        obj.add("remo");
        obj1.add("disco");
        obj1.add("dancer");
        System.out.println(obj.get(1));
        System.out.println(obj.addAll(obj1));
        System.out.println(obj1.get(0));
        System.out.println(obj1.get(1));
    }
}
