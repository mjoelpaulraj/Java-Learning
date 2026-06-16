public class FInfFibonacciNumbers extends ArrayMain{
    public static void main(String[]args){
        int[] n = ArrayMain.getArray();
        for(int i =0;i<n.length;i++){
            if(isFibanocci(n[i])){
                System.out.println(n[i]);
            }
        }
        }
        static boolean isFibanocci(int n){
            long a = 5L *n*n+4;
            long b = 5L *n*n-4;
            return isPerfectSquare(a)||isPerfectSquare(b);
        }
        static boolean isPerfectSquare(long g){
        long x = (long)Math.sqrt(g);
        return x*x==g;
        }
    }

