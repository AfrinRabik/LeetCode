class Solution 
{
    public int maxProfit(int[] prices) 
    {
        int min=prices[0];
        int max=0;int sub=0;
        for(int i=1;i<prices.length;i++)
        {
            
                min=Math.min(min,prices[i]);
            
            sub=prices[i]-min;
            max=Math.max(max,sub);
        }
        return max;
    }
}