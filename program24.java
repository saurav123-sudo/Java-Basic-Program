import java.util.*;
  public class program24 {
  public static void main (String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("enter the number");
  int num=scanner.nextInt();
  int sqr=num*num;
  int sqr1=num/10;
  int sqr2=num%10;
  int total=sqr1+sqr2;
  if (num==total)
  {
  System.out.println("it is a neon number");
  }

  else{

  System.out.println("it is not a neon number");
  

  }
  
 }

}
  


  

  


 