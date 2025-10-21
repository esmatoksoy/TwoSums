public class Solution2 {
public boolean isValid(String s){
        int n = s.length();
        for (int i = 0; i < n; i++) {// iterate through the string
            char start = s.charAt(i);
            if (start == '(' || start == '[' || start == '{') {
                boolean found = false;//check if a matching closing bracket is found
                for (int j = i + 1; j < n; j++) {// look for a matching closing bracket
                    char end = s.charAt(j);
                    if ((start == '(' && end == ')') ||// check for matching pairs
                        (start == '[' && end == ']') ||
                        (start == '{' && end == '}')) {
                        found = true;
                        break;
                    }
                }
                if (!found) return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Solution2 sol = new Solution2();
        String s = "a[elma(sen]";
        System.out.println(sol.isValid(s)); // true
    }
}
