class Solution 
{
    public int numberOfSubarrays(int[] nums, int k) 
    {
        int left = 0;
        int oddCount = 0;
        int totalNiceSubarrays = 0;
        int currentNiceCount = 0;

        for (int right = 0; right < nums.length; right++) {
           
            if (nums[right] % 2 != 0) {
                oddCount++;
                currentNiceCount = 0;
            }

           
            while (oddCount == k) {
                if (nums[left] % 2 != 0) {
                    oddCount--;
                }
                currentNiceCount++;
                left++;
            }

            
            totalNiceSubarrays += currentNiceCount;
        }

        return totalNiceSubarrays;
    }
}