import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class LongestSubstringWithNoRepeatingCharacters {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int len =0;
        int left =0;
        Set<Character> ch = new HashSet<>();
        for(int right =0;right <str.length();right++){
            while(ch.contains(str.charAt(right))){
                ch.remove(str.charAt(left));
                left++;
            }
            ch.add(str.charAt(right));
            len = Math.max(len, right - left + 1);
        }
        System.out.println(len);

}
}



