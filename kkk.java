import java.util.*;
  public class kkk {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("Enter a compound intrest principle,rate,time");
  double P = scanner.nextDouble();
  double R = scanner.nextDouble();
  double T = scanner.nextDouble();
  double I = (P*R*T) / 100;

  System.out.println("Enter compound intrest:=" + I);
  
  }
}

  
  
  