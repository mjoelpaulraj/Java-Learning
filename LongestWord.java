import java.util.Scanner;
public class LongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] st = str.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String s : st) {
            int len = s.length();
            if (len > sb.length()) {
                sb.delete(0, sb.length());
                sb.append(s);
            }
        }
        System.out.println(sb.toString());
    }
}