package DSA.Arrays;

public class LargestValue {

    public static int largestValue(int numbers[]) {
        int largest = Integer.MIN_VALUE;

        for( int i = 0; i<numbers.length; i++) {
            if(largest<numbers[i]) {
                largest = numbers[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int numbers[] = {2, 5, 9, 12, 3};

        System.out.println("Largest value is: " + largestValue(numbers));
    }
    
}
