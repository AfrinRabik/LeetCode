class Solution 
{
    public boolean isPalindrome(String s) 
    {
        s=s.toLowerCase();String res="";String res1="";
        for(int i=s.length()-1;i>=0;i--)
        {
            char c=s.charAt(i);
            if(Character.isLetter(c)||Character.isDigit(c))
              {
                res1+=c;
              }
        }
        for(char c:s.toCharArray())
        {
            if(Character.isLetter(c)||Character.isDigit(c))
            {
                res+=c;
            }
        }
        if(res1.equals(res))
        {
            return true;
        }
        return false;
    }
}