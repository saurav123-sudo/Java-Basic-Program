import java.util.*;
  public class thirprogram {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("calculate compoundintrest");
  int principle = scanner.nextInt();
  int rate = scanner.nextInt();
  int time = scanner.nextInt();
  
  double compoundintrest = principle*(Math.pow(1+rate/100.0,time))-principle;
  System.out.printf("compoundintrest = %.2F\n",compoundintrest);
  
  scanner.close();

  }

} 
 
  
