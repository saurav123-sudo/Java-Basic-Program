import java.util.*;
  public class program26 {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("enter the numbers");
  int num = scanner.nextInt();
  int num1=num/1000;
  int num2=(num/100)%10;
  int num3=(num/10)%10;
  int num4=num%10;
  int sum=num1+num2+num3+num4;
  int product=num1*num2*num3*num4;
  if (sum==product)
  {
  System.out.println("it is a spy number");
  }
  else {
  System.out.println("it is a not spy number");
  }
 }
}



