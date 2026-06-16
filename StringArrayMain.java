import java.util.Scanner;

public class StringArrayMain {
   static String [] getStringArray() {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        String[] arr = new String[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }
        return arr;
    }
}
