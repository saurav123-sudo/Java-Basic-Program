import java.util.*;
  public class kkk {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("Enter a compound intrest principle,rate,time");
  int P = scanner.nextDouble();
  int R = scanner.nextDouble();
  int T = scanner.nextDouble();
  int I = (P*R*T) / 100;

  System.out.println("Enter compound intrest:=" + I);
  
  }
}

  
  
  