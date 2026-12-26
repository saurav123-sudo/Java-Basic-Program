import java.util.*;
   public class sevenprogram {
     public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     int fara;

     System.out.printf("enter the fara :");
     fara = scanner.nextInt();

     double Celsius = (fara-32)* 5/9;
     System.out.printf("celsius %2f\n",Celsius);

     scanner.close();


     }

}




          
     