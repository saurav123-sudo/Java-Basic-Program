import java.util.*;
  public class tenprogram {
  public static void main(String[] args) { 
  Scanner sc = new Scanner(System.in);

  System.out.println("enter the side length of the equilateral        triangle: ");
  double side = sc.nextDouble();
  double area = (Math.sqrt(3) / 4) * Math.pow(side, 2);

  System.out.printf("Area = %.2f\n", area);
  sc.close();

  }

} 

  
