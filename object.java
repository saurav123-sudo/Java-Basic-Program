public class object  {
static int count = 0;

   object() { 
       count ++;
       }

   public static void main(String[] args) {
    object s1=new object ();
    object s2=new object ();
    object s3=new object ();
    object s4=new object ();

   
    System.out.println(object.count);
     }
   }