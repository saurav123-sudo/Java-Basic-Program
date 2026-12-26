import java.util.*;
  public class program22 {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  
  System.out.println("enter a three digit number");
  int number = scanner.nextInt();
  
  int number4 = number % 10;
  int number5 = (number/10) % 10;
  int number6 = number / 100;

  System.out.println("find number :" + number4 + number5 + number6);
  scanner.close();
  
  }

}

