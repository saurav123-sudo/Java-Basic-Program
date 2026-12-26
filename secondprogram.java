import java.util.Scanner; 
public class secondprogram {
     public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     
          System.out.println("Enter int value: ");
          int intvalue = sc.nextInt();
     
          System.out.println("Enter float value :");
          float floatvalue = sc.nextFloat();

          System.out.println("Enter Double value :");
          double doublevalue = sc.nextDouble();
    
          System.out.println("Enter char value :");
          char charvalue = sc.next().charAt(0);

          System.out.println("Enter boolean value :");
          boolean booleanvalue = sc.nextBoolean();


         System.out.println("Int:" + intvalue);
         System.out.println("Float:" + floatvalue);
         System.out.println("Double:" + doublevalue);
         System.out.println("Char:" + charvalue);
         System.out.println("boolean:" + booleanvalue);

         sc.close();

    }

}

