class Solution 
{
    public int countSegments(String s) 
    {
        s=s.trim();
        if(s.isEmpty())return 0;
        String[] w=s.split("\\s+");
        int count=0;
        for(String word:w)
        {
            count++;
        }
        return count;
    }
}