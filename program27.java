import java.util.*;
    public class program27 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("enter the alphabet");

    char ch = scanner.next().charAt(0);
    char result;
    if (ch>= 'A' && ch<= 'z') {
    result = (char) (ch-32);
    }
    else {
    result = ch;
    System.out.println("this is an not alphabet");
    } 

    System.out.println("Toggled alphabet :" + result);
    }

  }
    
    
    