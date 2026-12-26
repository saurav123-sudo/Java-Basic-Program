import java.util.*;
  public class monkey {
  public static void main(String[] args) {
  Scanner scanner = new Scanner(System.in);

  System.out.println("Enter a m n p k j");
  int m = scanner.nextInt();
  int n = scanner.nextInt();
  int p = scanner.nextInt();
  int k = scanner.nextInt();
  int j = scanner.nextInt();

 int bananamonkey = m/k;
 int peanutemonkey = p/j;

 int rembanana = m%k;
 int rempeanute = p%j;
 
 int totalDown = bananamonkey + peanutemonkey;

 if (rembanana > 0 || rempeanute > 0)  {
      totalDown =  totalDown + 1;
}
 int left = n - totalDown;

 if(left < 0 ) {
    left = 0;
System.out.println("Monkeys left on tree : " + left);
   
   }
  }
}

 







  
  
  


  
  