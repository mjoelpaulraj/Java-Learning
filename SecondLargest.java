import java.util.Scanner;
public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        int getSecondLargest = getSecondLargest(arr);
        System.out.println("The second largest element is: " + getSecondLargest);
    }
    static int getSecondLargest(int []arr){
    int largest = Integer.MIN_VALUE;
    int seclargest = Integer.MIN_VALUE;
    int size = arr.length;
    for(int i =0;i<size;i++){
        if(arr[i]>largest){
            seclargest = largest;
            largest = arr[i];
        }else if(arr[i]>seclargest && arr[i]!=largest){
            seclargest =arr[i];
        }
    }
    return seclargest;
}
}
