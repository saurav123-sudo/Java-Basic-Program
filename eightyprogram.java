import java.util.*;
  public class eightyprogram {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  System.out.println("enter the day");
  int days = scanner.nextInt();

  int years = days / 365;
  days = days - (years * 365);
  int months = days / 30;
  days = days - (months * 30);
  int weeks = days / 7;

  System.out.println("years = " + years);
  System.out.println("months = " + months);
  System.out.println("weeks = " + weeks);
  
  scanner.close();

  }

}

  
  
