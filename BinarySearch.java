import java.util.Scanner;

public class BinarySearch {
   static int search(int num ,int arr[]){
        int start = 0;
        int end = arr.length-1;
        int pos = -1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid]==num){
                pos = mid;
                return pos;
            }else if(arr[mid]<num){
                start = mid+1;

            }else {
                end =mid-1;
            }
        }
        return pos;
    }
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int size  =sc.nextInt();
        int [] arr = new int[size];
        for(int i =0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int searchelement = sc.nextInt();
        int ans =BinarySearch.search(searchelement,arr);
        if(ans==-1){
            System.out.println("The element is not found");
        }else {
            System.out.println("The element found in :"+ans);
        }
    }
}
