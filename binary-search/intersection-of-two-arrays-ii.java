class Solution
 {
    public int[] intersect(int[] nums1, int[] nums2)
    {
        int temp[]=new int[Math.min(nums1.length,nums2.length)];
        int index=0;
        boolean u[]=new boolean[nums2.length];
        for(int i=0;i<nums1.length;i++)
        {
            for(int j=0;j<nums2.length;j++)
            {
                if(nums1[i]==nums2[j]&& !u[j])
                {
                    
                    temp[index++]=nums1[i];
                    u[j]=true;
                    break;
                }
            }
        }
     
        return Arrays.copyOfRange(temp,0,index);
    }
}