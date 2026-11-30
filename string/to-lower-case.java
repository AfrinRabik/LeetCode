class Solution 
{
    public String toLowerCase(String s) 
    {
        String res="";
        for(int i=0;i<s.length();i++)
        {
            res+=Character.toLowerCase(s.charAt(i));
        }
        return res;
    }
}