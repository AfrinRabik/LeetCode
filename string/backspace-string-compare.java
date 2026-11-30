class Solution 
{
    public boolean backspaceCompare(String s, String t) 
    {
      char ch[]=new char[s.length()];
      char ch1[]=new char[t.length()];
      int index1=0;
      for(int i=0;i<ch.length;i++)
      {
        char c=s.charAt(i);
        if(c!='#')
        {
            ch[index1++]=c;
            
        }
        else if(index1>0)
        {
            index1--;
        }
      }
      int index2=0;
      for(int i=0;i<ch1.length;i++)
      {
        char c=t.charAt(i);
        if(c!='#')
        {
            ch1[index2++]=c;
        }
        else if(index2>0)
        {
            index2--;
        }
      }
      if(index1!=index2)
      {
        return false;
      }
      for(int i=0;i<index1;i++)
      {
        if(ch[i]!=ch1[i]) 
        {
            return false;
        }

      }
      return true;
    }
}