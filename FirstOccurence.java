import java.util.Scanner;

public class FirstOccurence {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First String");
        String st1 = sc.nextLine();
        System.out.println("Enter the Second String");
        String st2 = sc.nextLine();
        int start =Integer.MAX_VALUE;
        int end =0;
        for(char ch :st2.toCharArray()){
            if(st1.contains(String.valueOf(ch))){
                start  = Math.min(start,st1.indexOf(ch));
                end = Math.max(end,st1.indexOf(ch));
            }
        }
        String answer = st1.substring(start,end+1);
        System.out.println(answer);
    }
}
