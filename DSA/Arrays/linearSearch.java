package DSA.Arrays;

public class linearSearch {
    public static int LinearSearch(int numbers[], int key) {

        for(int i = 0; i<numbers.length; i++) {
            if (numbers[i] == key) {
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int numbers[] = {3, 5, 8, 10, 34};
        int key = 34;

        int index = LinearSearch(numbers, key);
        if(index == -1) {
            System.out.println("NOT FOUND");
        } else {
            System.out.println("Key is at index: " + index);
        }
    }
    
}
