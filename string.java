public class string {
    
    public static void main(String[] args) {
        String name="prasad"; //String literal these are stored in string pool
        String group=new String("cse"); //string objects are stored in heap
        // in heap if it have same string value it doesnot share memory 
        // in pool it checks if there is same value it reuses
        name="durgaprasad";
        String naam="durgaprasad";
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.trim());
        System.out.println(name.substring(1,7));
        System.out.println(name.replace("a", "u"));
        System.out.println(name.startsWith("d"));
        System.out.println(name.endsWith("d"));
        System.out.println(name.charAt(3));
        System.out.println(name.indexOf("d"));
        System.out.println(name.equals(naam));
    
    }
}
