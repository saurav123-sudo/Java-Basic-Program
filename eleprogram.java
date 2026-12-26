import java.util.*;
  public class eleprogram {
  public static void main(String[] args) {
  Scanner scanner = new Scanner (System.in);

  System.out.println("enter the marks of five subject");
  int Marks1 = scanner.nextInt();
  int Marks2 = scanner.nextInt();
  int Marks3 = scanner.nextInt();
  int Marks4 = scanner.nextInt();
  int Marks5 = scanner.nextInt();

  int total = Marks1+Marks2+Marks3+Marks4+Marks5;
  double percentage = total/5;
  System.out.println("percentage " + percentage);
  
  scanner.close()

}




   