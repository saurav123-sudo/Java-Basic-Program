import java.util.*;
  public class switchcase {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);
  System.out.println("Enter the day number 1-7");
  int week = scanner.nextInt();
  switch(week) {
  case 1:
  System.out.println("MONDAY");
  break;
  case 2:
  System.out.println("TUESDAY");
  break;
  case 3:
  System.out.println("WEDESDAY");
  break;
  case 4:
  System.out.println("THURSDAY");
  break;
  case 5:
  System.out.println("FRIDAY");
  break;
  case 6:
  System.out.println("SATURDAY");
  break;
  case 7:
  System.out.println("SUNDAY");
  break ;
  default:
  System.out.println("Default value");
 
  }
}
}
  
  