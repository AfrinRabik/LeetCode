class Solution 
{
    public int calculate(String s)
     {
           Stack<Integer> stack = new Stack<>();
        int result = 0;
        int sign = 1;
        int num = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '+') {
                result += sign * num;
                sign = 1;
                num = 0;
            } else if (c == '-') {
                result += sign * num;
                sign = -1;
                num = 0;
            } else if (c == '(') {
                stack.push(result);
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * num;
                result *= stack.pop(); // multiply with the sign outside the parenthesis
                result += stack.pop(); // add the result outside the parenthesis
                num = 0;
            }
        }
        
        result += sign * num;
        
        return result;
    }
}