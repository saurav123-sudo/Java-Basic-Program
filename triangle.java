import java.util.*;
  public class triangle {
  public static void main(String[] x) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("Enter side A: ");
  int A = scanner.nextInt();

  System.out.println("Enter side B: ");
  int B = scanner.nextInt();

  System.out.println("Enter side C: ");
  int C = scanner.nextInt();

  if (A + B > C && A + C > B && B + C > A) {
  System.out.println("Valid Triangle");

  } else { 
  System.out.println("Invalid Triangle");
  }
  scanner.close();
  }
}

  
