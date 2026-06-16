public class SortByFactors extends ArrayMain {
    public static void main(String[] args) {
        int[] arr = ArrayMain.getArray();
        int[] fact = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            fact[i]= countFactor(arr[i]);
        }
        sortArray(arr,fact);
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
    static int countFactor(int num){
        int count =0;
        for(int i =1;i<=num;i++){
            if(num%i==0){
                count++;
            }
        }
        return count;
    }
    static void sortArray(int[]arr, int[]fact){
        int size = arr.length;
        for(int i =0;i<size-1;i++){
           int  pos =i;
            for(int j =i+1;j<size;j++){
                if(fact[j]<fact[pos]){
                    pos = j;
                }
            }
            if(pos!=i) {
                int temp = fact[i];
                fact[i] = fact[pos];
                fact[pos] = temp;
                int temp2 = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp2;
            }
        }
    }

}