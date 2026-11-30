class Solution 
{
    public int maximumWealth(int[][] accounts)
    {
        int res=0;
        for(int i=0;i<accounts.length;i++)
        {
            int row=0;
            for(int j=0;j<accounts[0].length;j++)
            {
                row=row+accounts[i][j];
            }
             res=Math.max(res,row);
        }
        
        return res;
    }
    }