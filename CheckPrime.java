import java.util.Scanner;

public class CheckPrime {
    public static void main(String[]args){
        Scanner sc  = new Scanner(System.in);
        int num = sc.nextInt();
        if(checkPrime(num)){
            System.out.println("The Number is Prime");
        }else{
            System.out.println("The Number is not Prime");
        }
    }
    static boolean checkPrime(int n ){
        if(n<=1){
            return false;
        }else{
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    return false;
                }
            }
        }
        return true;
    }
}
