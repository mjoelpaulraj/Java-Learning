import java.util.Scanner;

public class ArrayMain {
        Scanner sc = new Scanner(System.in);
        int [] getArray() {
            System.out.print("Enter the size of the array: ");
            int n = sc.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements of the array:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            return arr;
        }

}