class Solution 
{
    public int evalRPN(String[] tokens) 
    {
        Stack<Integer> st=new Stack<>();
        for(String t:tokens)
        {
            
            if(t.equals("+")||t.equals("-")||t.equals("*")||t.equals("/"))
            {
                int b=st.pop();
                int a=st.pop();
                int r=0;
                switch(t)
                {
                    case "+":
                    r=a+b;
                    break;
                    case "-":
                    r=a-b;
                    break;
                    case "*":
                    r=a*b;
                    break;
                    case "/":
                    r=a/b;
                    break;


                }
                st.push(r);
               
            }
             else
                {
                    st.push(Integer.parseInt(t));
                }
        }
        return st.pop();
    }
}