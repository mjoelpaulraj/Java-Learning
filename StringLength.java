import java.util.*;
public class StringLength {

    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        String st = sc.nextLine();
        StringLength sl = new StringLength();
        int size =sl.findLength(st);
        System.out.println(size);
    }
    int findLength(String str) {
        char ch [] = str.toCharArray();
        int i =0;
        for (char c :ch){
            i++;
        }
        return i;
    }
}
