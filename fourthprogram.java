import java.util.Scanner;
  public class fourthprogram {
     public static void main(String[] args) {
     Scanner scanner = new Scanner (System.in);

     System.out.println("enter the length of rectangle:");
     double length = scanner.nextDouble();

     System.out.println("enter the breadth of rectangle:");
     double breadth = scanner.nextDouble();

     double area = length * breadth;

     System.out.println("area of the rectangle =" +area);
 
     scanner.close();

     }

}