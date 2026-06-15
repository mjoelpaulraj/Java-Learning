public class Permutation extends StringMain {
    public static void main(String[]args){
        StringMain sm = new StringMain();
        String st = sm.getString();
        permute(st,"",2);
    }
    static void permute(String s,String ans,int n){
        if(ans.length()==n){
            System.out.println(ans);
            return;
        }
        for(int i=0;i<s.length();i++){
            String remain = s.substring(0,i)+s.substring(i+1);
            permute(remain,ans+s.charAt(i),n);
        }
    }

}
