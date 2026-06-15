public class MaximumConsecutiveOnes extends ArrayMain{
    public static void main(String[]args){
        ArrayMain sm = new ArrayMain();
        int arr[] = sm.getArray();
        int size  = arr.length;
        int ans =0;
        int currentones =0;
        for(int i =0;i<size;i++){
            if(arr[i]!=1){
                ans = Math.max(currentones,ans);
                currentones=0;
            }else {
                currentones++;
            }
        }
        ans = Math.max(currentones,ans);
        System.out.println(ans);
    }
}
