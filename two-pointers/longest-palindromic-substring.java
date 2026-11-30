class Solution
 {
    static int maxlen=0;
    static int start=0;
   public static void palindrome(String s,int left,int right)
   {
    while(left>=0&&right<s.length()&&s.charAt(left)==s.charAt(right))
    {
        left--;
        right++;
    }
    int len=right-left-1;
    if(len>maxlen)
    {
        maxlen=len;
        start=left+1;
    }
   }
    public String longestPalindrome(String s) 
    {
       
        maxlen = 0;
        start = 0;
        for(int i=0;i<s.length();i++)
        {
         palindrome(s,i,i);
         palindrome(s,i,i+1);
        }
           
        String res=s.substring(start,start+maxlen);
        return res;
        
    }
}