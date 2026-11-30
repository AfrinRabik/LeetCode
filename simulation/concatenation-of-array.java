class Solution
 {
    public int[] getConcatenation(int[] nums)
    { 
        int n=nums.length;
      int index=0;
      int temp[]=new int[2*n];
      for(int i=0;i<nums.length;i++)
      {
        temp[index++]=nums[i];
       
            temp[i+n]=nums[i];
      
      }
      return temp;  
    }
}