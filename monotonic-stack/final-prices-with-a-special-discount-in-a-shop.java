class Solution 
{
    public int[] finalPrices(int[] prices)
    {
        int n=prices.length;
        int temp[]=new int[n];
        int index=0;
        int res=0;
        for(int i=0;i<n;i++)
        {
            int discount=0;
            for(int j=i+1;j<n;j++)
            {
                if(prices[j]<=prices[i])
                {
                    discount=prices[j];
                    break;
                }
                
            }
            temp[i]=prices[i]-discount;

        }
    return temp;
    }
}