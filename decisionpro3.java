import java.util.*;
  public class decisionpro3 {
  public static void main(String[] x) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("Enter a A");
  int A = scanner.nextInt();
  
  System.out.println("Enter a B");
  int B = scanner.nextInt();
 
  System.out.println("Enter a C");
  int C = scanner.nextInt();

  if (A==B && B==C)  {
  System.out.println("Equilateral");
  } else if (A==B || B==C || B==C) {
  System.out.println("Isosceles");
  } else {
  System.out.println("Scalene");
  
   }
  } 
}


  