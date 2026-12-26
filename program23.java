import java.util.*;
  public class program23 {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("enter an three digit number");
  int number = scanner.nextInt();

  int frist = number / 100;
  int last = number % 10;
  
  int sum = frist + last;
  System.out.println("sum of frist and last digit :" + sum);
  scanner.close();

  }

}  
  