import java.util.Stack;

class ExpressionValidity extends StringMain {
    static void main(String[] args) {
        StringMain sm = new StringMain();
        String st = sm.getString();
        if (isValid(st)) {
            System.out.println("Valid Expression");
        } else {
            System.out.println("Invalid Expression");
        }
    }
    static boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        char prev = '\0';

        for (char ch : s.toCharArray()) {

            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (st.isEmpty())
                    return false;
                if (isOperator(prev))
                    return false;
                char top = st.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '['))
                    return false;
            }
            else if (isOperator(ch)) {

                if (prev == '\0')
                    return false; // starts with operator
                if (isOperator(prev))
                    return false; // ++, +*, etc.
            }
            prev = ch;
        }

        if (isOperator(prev))
            return false; // ends with operator

        return st.isEmpty();
    }
    static boolean isOperator(char c){
        if(c=='+'||c=='-'||c=='*'||c== '/'||c=='%'){
            return true;
        }
        return false;
    }

}
