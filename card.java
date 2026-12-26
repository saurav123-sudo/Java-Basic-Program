import java.util.*;
  public class card {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("enter your credit score");  
  int a=scanner.nextInt();
  
  System.out.println(a > 750 ? "YES" : "NO");
  scanner.close();
  }
}

   
  
  