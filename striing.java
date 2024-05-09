public class striing {
    public static void main(String[] args) {
        String s="prasad";
        System.out.println(s.indexOf('a'));
        System.out.println(s.charAt(2));
        String name=new String("prasad");
        System.out.println(name);
        String firstname=name.intern();
        System.out.println(firstname);
        byte ar[]={97,77,70,71};
        String gfg=new String(ar);
        System.out.println(gfg);
        
    }
}
