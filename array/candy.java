class Solution {
    public int candy(int[] ratings) {
        int n=ratings.length;
        int candies[]=new int[n];
        int candies2[]=new int[n];
        for(int i=0;i<n;i++)
        {
            candies[i]=1;
        }
        for(int i=1;i<n;i++)
        {
            if(ratings[i]>ratings[i-1])
            {
                candies[i]=candies[i-1]+1;
            }
        }
        for(int i=0;i<n;i++)
        {
            candies2[i]=1;
        }
        for(int i=n-2;i>=0;i--)
        {
            if(ratings[i]>ratings[i+1])
            {
                candies2[i]=candies2[i+1]+1;
            }
        }
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=Math.max(candies2[i],candies[i]);
        }
        return sum;
        
    }
}