class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int o = 0;
        
        for (char c : s.toCharArray()) {
            if ((c == '(' && o++ > 0) || 
                (c == ')' && o-- > 1)) {
                result.append(c);
            }
        }

        return result.toString();
    }
}