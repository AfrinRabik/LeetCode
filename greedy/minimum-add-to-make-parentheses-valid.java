class Solution 
{
    public int minAddToMakeValid(String s) 
    {
        char ch[]=s.toCharArray();int o=0,c=0;
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]=='(')
            {
                o++;
            }
            else 
            {
                if(o>0)
                {
                    o--;
                }
                else
                {
                    c++;
                }
            }

        }
        return o+c;
    }
}