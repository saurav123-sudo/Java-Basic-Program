import java.util.*;
  public class program21 {
  public static void main(String[] args) {
  Scanner scanner = new Scanner (System.in);

  System.out.println("reverse the number without using loop");
  int num = scanner.nextInt();

  int num1=num%10;
  int num2=(num/10)%10;
  int num3=num/100;

  System.out.println("reversenumber:"+ num1+num2+num3);

  scanner.close();

  }
}
 
  
  