class Solution 
{
    public boolean rotateString(String s, String goal) 
    {
      if(s.length()!=goal.length()) return false;
       char ch[]=s.toCharArray();
   
        for(int i=0;i<=ch.length;i++)
        {
           char temp=ch[0];
           for(int j=0;j<ch.length-1;j++)
           {
            ch[j]=ch[j+1];
           }
            ch[ch.length-1]=temp;
            String s1=new String(ch);

            if(s1.equals(goal))return true;
           
           
            
        }
        return false;
    }
}