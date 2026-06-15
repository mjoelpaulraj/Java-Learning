import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int missingNumber = getMissingNumber(arr);
        System.out.println("The missing number is: " + missingNumber);
    }
    static int getMissingNumber(int []arr) {
        int size = arr.length;
        int totsum = size * (size + 1) / 2;
        int arrsum = 0;
        for (int i = 0; i < size; i++) {
            arrsum += arr[i];
        }
        return totsum - arrsum;
    }
}


