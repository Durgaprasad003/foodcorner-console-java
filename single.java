class database{
    private static database obj;
    private database()
    {

    }
    public static database getInstance ()
    {
          if(obj==null)
          {
            obj=new database();
          }
          return obj;
    }
    public void getConnection() {
        System.out.println("You are now connected to the database.");
    }
}
/**
 * single
 */
public class single {

    public static void main(String[] args) {
       
        database d1;
        d1=database.getInstance();
        d1.getConnection();
    }
}