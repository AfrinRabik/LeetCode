class Solution 
{
    public String reversePrefix(String word, char ch) 
    {
        char c[]=word.toCharArray();
        int start=0;
        int t1=-1;
        for(int i=0;i<c.length;i++)
        {
            if(c[i]==ch)
            {
                t1=i;
                break;
            }
        }
        if(t1==-1) return word;
        while(start<t1)
        {
            char temp=c[start];
            c[start]=c[t1];
            c[t1]=temp;
            start++;
            t1--;
        }
        return new String(c);
    }
}