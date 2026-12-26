import java.util.*;
  public class program25 {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("enter the numbers");
  int num = scanner.nextInt();
  String revers=new StringBuilder (String.valueOf(num)).reverse().toString();
  if (String.valueOf(num).equals(revers)) 
  {
  System.out.println("it is a palindrome");
  }

  else{

  System.out.println("it is not a palindrome");

  }
 }
}


   
  
   