class Solution {
    public int arrangeCoins(int n) {
        int c=0;long sum=0;
        
        for(int i=1;i<=n;i++)
        {
            sum+=i;
             if(sum<=n)
            {
                c++;
            }
            else 
            {
                break;
            }
        }
       
        return c;
    }
}