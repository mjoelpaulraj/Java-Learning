import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class FirstNonRepeatingCharacter {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
       int [] arr = new int[26];

       for(char c :st.toCharArray()){
           arr[c-'a']++;
       }
        for(char c :st.toCharArray()){
            if(arr[c-'a']==1){
                System.out.println(c);
                break;
            }
        }
    }
}
