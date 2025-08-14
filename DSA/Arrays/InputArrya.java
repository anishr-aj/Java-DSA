package DSA.Arrays;
import java.util.*;

public class InputArrya {
    public static void main(String[] args) {
        System.out.println("Enter number of Physics, chemisty and maths");
        int marks[] = new int[10];
        
        Scanner sc = new Scanner(System.in);

        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("Physics: " + marks[0]);
        System.out.println("Chemistry: " + marks[1]);
        System.out.println("Maths: " + marks[2]);
    }
}
