public class Combination extends StringMain {
    public static void main(String[]args){
        StringMain sm = new StringMain();
        String st = sm.getString();
        getCombination(st,"",0,2);

    }
    static void getCombination(String st, String ans, int start , int size){
        if(ans.length()==size){
            System.out.println(ans);
            return ;
        }
        for(int i =start;i<st.length();i++){
            getCombination(st,ans+st.charAt(i),i+1,size);
        }
    }
}
