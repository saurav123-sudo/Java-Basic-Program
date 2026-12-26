import java.util.*;

public class lowercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        for (int i = 0; i < T; i++) {
            int X = sc.nextInt();
            int Y = sc.nextInt();

            String ans = (X<Y) ? "FIRST": (Y<X) ? "SECOND" :"ANY";

            System.out.println(ans);
            sc.close();
        }
    }
}