class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int cs=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++)
        {
            int left=i+1;
            int right=nums.length-1;
            while(left<right)
            {
                int css=nums[i]+nums[left]+nums[right];
                if(css==target)
                {
                    return target;
                }
                if(Math.abs(target-css)<Math.abs(target-cs))
                {
                    cs=css;
                }
                if(css<target)
                {
                    left++;
                }
                else
                {
                    right--;
                }
            }
        }
        return cs;
    }
}