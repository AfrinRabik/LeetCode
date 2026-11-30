class Solution {
    public int search(int[] nums, int target) {
        boolean b=false;int index=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==target)
            {
                b=true;
                index=i;
            }
        }
        if(b==false)
        {
            return -1;
        }
        return index;
    }
}