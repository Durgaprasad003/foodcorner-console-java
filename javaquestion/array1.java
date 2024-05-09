package javaquestion;

public class array1 {
   public static void main(String[] args) {
    int marks[]={44,33,1,2,76,87,999};
    for(int i=0;i<marks.length;i++)
    {
        int  first=marks[0];
        if(marks[i]>first)
        {
            first=marks[i];
            System.out.println(first);
            System.out.println("enter your strngs");
            
        }

        System.out.println("no");
    }
   }
}
