import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class CountOccurenceOfEachWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[] st = str.split(" ");
       HashMap<String,Integer> map = new HashMap<>();
       for(String s:st){
           map.put(s,map.getOrDefault(s,0)+1);
       }
       for(Map.Entry<String,Integer> entry :map.entrySet()){
           System.out.println(entry.getKey()+" "+entry.getValue());
       }
    }
}
