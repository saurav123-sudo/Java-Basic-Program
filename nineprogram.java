import java.util.*;
  public class nineprogram {
  public static void main(String[] args) {
  Scanner scanner = new Scanner (System.in);

  System.out.println("enter the frist angle");
  int angle1 = scanner.nextInt();

  System.out.println("enter the second angle");
  int angle2 = scanner.nextInt();

  int thirdangle = 180 - (angle1 + angle2);
  System.out.println("Third angle = " + thirdangle);


 scanner.close();

 }

}

 