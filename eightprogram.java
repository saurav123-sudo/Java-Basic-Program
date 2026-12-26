import java.util.*;
  public class eightprogram {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int Celsius;
    System.out.println("enter the Celsius :");
    Celsius = scanner.nextInt();
    
    double Fahrenheit = (Celsius * 9 / 5) + 32;
    System.out.printf("Fahrenheit = %.1f\n" , Fahrenheit);
   
    scanner.close();

    }

}


      