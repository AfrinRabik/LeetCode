class Solution 
{
    public int[] intersection(int[] nums1, int[] nums2) 
    {
       
    int index=0;
    int temp[]=new int[Math.min(nums1.length,nums2.length)];
    for(int i=0;i<nums1.length;i++)
    {
      boolean isduplicate=false;
      for(int j=0;j<index;j++)
      {
        if(nums1[i]==temp[j])
        {
          isduplicate=true;
          break;
        }
      }
      if(isduplicate==false)
      { 
        for(int k=0;k<nums2.length;k++)
         {
          if(nums1[i]==nums2[k])
            {
            temp[index++]=nums2[k];
            break;
            }
         }
        
      }
      
    }
    int result[]=new int[index];
    for(int i=0;i<index;i++)
    {
        result[i]=temp[i];
    }
  return result;
}

}    
