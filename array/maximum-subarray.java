class Solution {
    public int maxSubArray(int[] nums) {
        int csum=0;
        int msum=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            int s=nums[i];
            int os=csum+nums[i];
            csum=Math.max(s,os);
            msum=Math.max(csum,msum);
        }
        return msum;
    }
}