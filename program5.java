import java.util.*;
  public class program5 {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  System.out.println("Enter a number");
  int number = scanner.nextInt();
  
  if (number % 5 == 0 && number % 11 == 0 ) {
  System.out.println("Divisible by 5 and 11");

  } else {
  System.out.println("Not divisible by both 5 and 11");

  scanner.close();

  }
 }
}
 
  