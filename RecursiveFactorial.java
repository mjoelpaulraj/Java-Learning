import java.util.Scanner;

public class RecursiveFactorial {
    static int recursive(int n){
        if (n==0||n==1){
            return 1;
        }
            return n* recursive(n-1);

    }
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int num =sc.nextInt();
        int fact = recursive(num);
        System.out.println(fact);

    }
}
