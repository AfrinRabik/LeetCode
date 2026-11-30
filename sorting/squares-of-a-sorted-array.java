class Solution 
{
    public int[] sortedSquares(int[] nums)
    {   
        int square=0;
        int temp[]=new int[nums.length];
        int index=0;
        for(int i=0;i<nums.length;i++)
        {
            temp[index++]=(nums[i]*nums[i]);
        }
    for(int i=0;i<nums.length;i++)
    {
        nums[i]=temp[i];
    }
   Arrays.sort(nums);
   return nums;
    }
}