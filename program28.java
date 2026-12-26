import java.util.Scanner;

public class program28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        double hra = basic * 0.20;  
        double da = basic * 0.10;  
        double pf = basic * 0.12;   

        double gross = basic + hra + da;
        double net = gross - pf;

        System.out.println("Basic Salary : " + basic);
        System.out.println("HRA (20%)    : " + hra);
        System.out.println("DA (10%)     : " + da);
        System.out.println("Gross Salary : " + gross);
        System.out.println("PF (12%)     : " + pf);
        System.out.println("Net Salary   : " + net);
    }
}