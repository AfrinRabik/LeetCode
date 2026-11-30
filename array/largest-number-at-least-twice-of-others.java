class Solution {
    public int dominantIndex(int[] nums) {
      if (nums.length == 0) return -1;
        
        int maxIndex = 0;
        int maxValue = nums[0];
        
        // Find the largest element
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > maxValue) {
                maxValue = nums[i];
                maxIndex = i;
            }
        }
        
        // Check if it's at least twice every other number
        for (int i = 0; i < nums.length; i++) {
            if (i != maxIndex && maxValue < 2 * nums[i]) {
                return -1;
            }
        }
        
        return maxIndex;  
    }
}