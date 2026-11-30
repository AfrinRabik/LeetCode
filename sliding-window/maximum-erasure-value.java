class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int left=0;
        int ans=0;int maxi=0;
        Set<Integer> set=new HashSet<>();
        for(int right=0;right<nums.length;right++)
        {
            while(set.contains(nums[right]))
            {
                ans-=nums[left];
                set.remove(nums[left]);
                left++;
            }
            set.add(nums[right]);
            ans+=nums[right];
            maxi=Math.max(maxi,ans);
        }
        return maxi;
    }
}