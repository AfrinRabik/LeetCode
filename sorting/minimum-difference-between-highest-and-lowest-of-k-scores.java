class Solution 
{
    public int minimumDifference(int[] nums, int k) 
    {
        if(k==1)
        {
            return 0;
        }
        Arrays.sort(nums);
        int mindiff=Integer.MAX_VALUE;
        for(int right=0;right<=nums.length-k;right++)
        {
            int difference=nums[right+k-1]-nums[right];
            mindiff=Math.min(mindiff,difference);
        }
        return mindiff;
    }
}