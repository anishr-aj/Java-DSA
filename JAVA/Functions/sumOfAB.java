package Functions;

import java.util.*;

public class sumOfAB {
    public static void sumAB( int a, int b) {
        System.out.println(a+b);
    }
    public static void main(String args[]) {
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       int b = sc.nextInt();
       sumAB(a, b);
    }
}
