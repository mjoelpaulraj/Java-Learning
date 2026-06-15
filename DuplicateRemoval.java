import java.util.*;
public class DuplicateRemoval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the size of the Next Array:");
        int size2 = sc.nextInt();
        int[] arr2 = new int[size2];
        for (int i = 0; i < size2; i++) {
            arr2[i] = sc.nextInt();
        }
        removeDuplicateElements(arr, arr2);
    }
    static void removeDuplicateElements(int[] arr, int[] arr2) {
        Set<Integer> set = new LinkedHashSet<>();
        for (int i : arr) {
            set.add(i);
        }
        for (int j : arr2) {
            set.add(j);
        }

    for(int each :set){
        System.out.println(each);
    }
    }
}