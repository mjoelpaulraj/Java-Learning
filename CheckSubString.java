import java.util.Scanner;
public class CheckSubString {
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the first String:");
    String st1 = sc.nextLine();
    System.out.println("Enter the Second String:");
    String st2 = sc.nextLine();
    char [] ch1 = st1.toCharArray();
    char [] ch2 = st2.toCharArray();
    int count =0;
    int len1 =ch1.length;
    int len2 = ch2.length;
    int i=0;
    int j =0;
    while(i<len1){
        if(ch1[i]==ch2[j]){
            j++;
            count++;
            if(count==len2){
                System.out.print(i-len2+1);
                break;
            }
        }else{
            j=0;
            count=0;
        }
        i++;
    }
}
}
