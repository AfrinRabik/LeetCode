class Solution 
{
    public int minimumRecolors(String blocks, int k) 
    {
        String s=blocks;int c=0;
        for(int i=0;i<k;i++)
        {
            if(s.charAt(i)=='W')
            {
                c++;
            }
        }
        int minlen=c;
        for(int right=k;right<s.length();right++)
        {
            int left=right-k;
            if(s.charAt(left)=='W')
            {
                c--;
            }
            if(s.charAt(right)=='W')
            {
                c++;
            }
            minlen=Math.min(minlen,c);

        }
        return minlen;
    }
}