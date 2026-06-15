import java.util.*;
public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements:");
        for(int i =0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the Target:");
        int target = sc.nextInt();
        int [] ans = new int[2];
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i =0;i<size;i++){
            if(hm.containsKey(target-arr[i])){
                ans[0]=hm.get(target-arr[i]);
                ans[1]=i;
                break;
            }
            hm.put(arr[i],i);
        }
        for (int pos : ans){
            System.out.println(pos);
        }
    }
}

