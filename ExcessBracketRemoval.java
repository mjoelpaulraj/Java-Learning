public class ExcessBracketRemoval extends StringMain{
    static void main(String[]args){
        StringMain sm = new StringMain();
        String st = sm.getString();
        String ans = removeExcessBracket(st);
        System.out.println(ans);
    }
   static String removeExcessBracket(String s){
        StringBuilder temp = new StringBuilder();

        int open = 0;

        // Remove extra closing brackets
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                open++;
                temp.append(ch);
            } else if (ch == ')') {
                if (open > 0) {
                    open--;
                    temp.append(ch);
                }
            } else {
                temp.append(ch);
            }
        }

        StringBuilder result = new StringBuilder();

        // Remove extra opening brackets
        for (int i = temp.length() - 1; i >= 0; i--) {
            char ch = temp.charAt(i);

            if (ch == '(' && open > 0) {
                open--;
            } else {
                result.append(ch);
            }
        }

        return result.reverse().toString();
    }


}
