class Solution 
{
    public String addStrings(String num1, String num2) 
    {
      int i=num1.length()-1;
      int j=num2.length()-1;
      int maxLen=Math.max(num1.length(),num2.length());
      char[] sb=new char[maxLen+1];
      int carry=0;
    int k=maxLen;
      while(i>=0||j>=0||carry>0)
      {
        int sum=carry;
        if(i>=0)sum+=num1.charAt(i--)-'0';
        
        if(j>=0) sum+=num2.charAt(j--)-'0';
        
       sb[k--]=(char)((sum%10)+'0');
        carry=sum/10;
      }
        if(sb[0]==0) return new String(sb,1,maxLen);
        else return new String(sb);
      
   
    }
}