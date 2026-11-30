class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int size=3;
        int product=nums[nums.length-1]*nums[nums.length-2]*nums[nums.length-3];
        int p1=nums[0]*nums[1]*nums[nums.length-1];
        int max=Math.max(product,p1);
        return max;
        
        
    }
}