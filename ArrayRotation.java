import java.util.Scanner;

class  ArrayRotation extends ArrayMain {
    public static void main(String[]args) {
        ArrayRotation ar  = new ArrayRotation();
        int [] arr = ar.getArray();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of times to rotate:");
        int k = sc.nextInt();
        int size = arr.length;
        k = k%size;
        reverse(arr,0,size-1);
        reverse(arr,0,k);
        reverse(arr,k+1,size-1);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
    static void reverse(int []arr,int start,int end){
        while(start<end){
            int temp = arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

}
