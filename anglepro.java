import java.util.*;
  public class anglepro {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  System.out.println("Enter a three angle of triangle");

  int a = scanner.nextInt();
  int b = scanner.nextInt();
  int c = scanner.nextInt();
  
  if (a+b+c == 180) {
  System.out.println("triangle is valid");
  } else { 
  System.out.println("triangle is not valid");

  }
 }
}

