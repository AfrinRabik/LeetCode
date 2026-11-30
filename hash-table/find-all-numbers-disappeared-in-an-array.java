class Solution 
{
    public List<Integer> findDisappearedNumbers(int[] nums) 
    {
        boolean s[]=new boolean[nums.length+1];
        List<Integer> missing=new ArrayList<>();
        

        for(int i=0;i<nums.length;i++)
        {
            s[nums[i]]=true;
        }
        for(int i=1;i<=nums.length;i++)
        {
            if(!s[i])
            {
                missing.add(i);
            }
        }
        return missing;
    }
}