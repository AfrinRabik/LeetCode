class Solution 
{
    public int findNumbers(int[] nums) 
    { int c1=0;int r=0;
        for(int i=0;i<nums.length;i++)
        { int count=0;
            while(nums[i]!=0)
            {
                r=nums[i]%10;
                count++;
                nums[i]=nums[i]/10;
            }
        if(count%2==0)
        {
            c1++;
        }
            
        }
        return c1;
    }
}