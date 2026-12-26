import java.util.*;
  public class programangle {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("Enter third angle of the triangle");
  int A = scanner.nextInt();
  int B = scanner.nextInt();
  int C = 180 - (A+B);
  
  System.out.println("third angle =:" + C);
  scanner.close();
  }
}


  