import java.util.*;
  public class twlprogram {
  public static void main(String[] args) {
  Scanner scanner = new Scanner (System.in);
  System.out.println("enter the simple intrest");
  int principle = scanner.nextInt();
  int rate = scanner.nextInt();
  int time = scanner.nextInt();
  double total = (principle*rate*time)/100;
  System.out.println("simple intrest = "+ total);
  
  scanner.close();
  
  }

}


 
