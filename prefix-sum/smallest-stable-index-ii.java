class Solution 
{
    public int firstStableIndex(int[] nums, int k) 
    {
        int maximum[]=new int[nums.length];
        int minimum[]=new int[nums.length];
        maximum[0]=nums[0];
        minimum[nums.length-1]=nums[nums.length-1];
        for(int i=1;i<nums.length;i++)
        {
            maximum[i]=Math.max(maximum[i-1],nums[i]);
        }
        for(int i=nums.length-2;i>=0;i--)
        {
            minimum[i]=Math.min(minimum[i+1],nums[i]);
        }
        for(int i=0;i<nums.length;i++)
        {
            if(maximum[i]-minimum[i]<=k)
            {
                return i;
            }
        }
        if(nums.length==0)
        {
            return -1;
        }
        return -1;
    }
}