import java.util.Arrays;
import java.util.Scanner;

public class Anagram {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String str2 = sc.nextLine();
        char[] arr1= str.toCharArray();
        char [] arr2=str2.toCharArray();
        if(checkAnagram(arr1,arr2)){
            System.out.println("It is a Anagram");
        }else{
            System.out.println("It is not an Anagram");
        }
    }
    static boolean checkAnagram(char [] ch1,char [] ch2){
        if(ch1.length!=ch2.length){
            return false;
        }
        Arrays.sort(ch1);
        Arrays.sort(ch2);
      return Arrays.equals(ch1,ch2);
    }
}
