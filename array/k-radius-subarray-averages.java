class Solution {
    public int[] getAverages(int[] nums, int k) {
        int left=0;long avg=0;long sum=0;
        int temp[]=new int[nums.length];
        for(int i=0;i<temp.length;i++)
        {
            temp[i]=-1;
        }
        if(k==0)
        {
            return nums;
        }
        for(int right=0;right<nums.length;right++)
        {
            sum+=nums[right];
            if(right-left+1>(k*2+1))
            {
                sum-=nums[left];
                left++;
            }

            if((right-left+1)==(k*2+1))
            {
                int t=2*k+1;
                avg=sum/t;
                temp[right-k]=(int)avg;
            }
           
        }
        return temp;
    }
}