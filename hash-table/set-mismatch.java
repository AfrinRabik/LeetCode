class Solution 
{
    public int[] findErrorNums(int[] nums) 
    {
       
         int t1[]=new int[nums.length+1];
         int dup=-1;int missing=-1;
         for(int num:nums)
         {
            t1[num]++;
         }
    for(int i=1;i<=nums.length;i++)
    {
        if(t1[i]==2) dup=i;
        if(t1[i]==0) missing=i;
        
    }
    return new int[]{dup,missing};
    }
}