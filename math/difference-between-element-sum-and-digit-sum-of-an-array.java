class Solution 
{
    public int differenceOfSum(int[] nums) 
    {
        int r=0;int s=0;int sum=0;int sum1=0;int sum2=0;
        for(int i=0;i<nums.length;i++)
        {  
            sum1+=nums[i];
            
            if(nums[i]>9)
            {
               while(nums[i]!=0)
                {
                    r=nums[i]%10;
                    s=s+r;
                    nums[i]=nums[i]/10;
                }
            }
            else
            {
               
               	sum+=nums[i];
            }
            sum2=sum+s;
           
            
        }
        return sum1-sum2;
    }
}