public class EquilbriumIndex extends ArrayMain{
    public static void main(String[]args){
    int [] arr = ArrayMain.getArray();
    int size = arr.length;
    int right = 0;
    for(int i =0;i<size;i++){
        right += arr[i];
    }
    int index =-1;
    int left=0;
    for(int i =0;i<size;i++){
        right -=arr[i];

        if(left ==right){
            index = i;
            break;
        }
        left+=arr[i];
    }
   System.out.println(index);
    System.out.println(arr[index]);
}
}
