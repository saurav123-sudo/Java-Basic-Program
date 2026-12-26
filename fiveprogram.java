import java.util.Scanner;
  public class fiveprogram{
  public static void main(String[] args){
  Scanner scanner = new Scanner (System.in);  

  System.out.println("enter the radius of the circle: ");
  double radius = scanner.nextDouble();

  double diameter = 2 * radius;
  double area = Math.PI * radius;

  double circumference = 2 * Math.PI * radius;

  System.out.println("Diameter = %.2f\n,Diameter");
  System.out.println("area = %.2f\n, area");
  System.out.println("circumference = %.2f\n,circumference");

  scanner.close();

  }

}