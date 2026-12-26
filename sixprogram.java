import java.util.*;
  public class sixprogram {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    int cen;
    System.out.println("enter Cen :");
    cen = scanner.nextInt();
  
    double meters = cen /100;
    double kilometer = cen / 1000000;

    System.out.printf("meter = %.2f\n", meters);
    System.out.printf("kilometer = %.6f\n", kilometer);

    scanner.close();

    }

}

 
    
