class Solution 
{
    public String defangIPaddr(String address)
    {
        
        char ch[]=address.toCharArray();
        String result="";
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]=='.')
            {
                result=result+"[.]";
            }
           else
           {
            result=result+ch[i];
           }
            
        }
        return result;
    }
}