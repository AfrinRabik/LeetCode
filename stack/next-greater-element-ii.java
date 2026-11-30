class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st=new Stack<>();
     
        int n=nums.length;
        for(int i=n-1;i>=0;i--)
        {
            st.push(nums[i]);
        }
           int temp[]=new int[nums.length];
        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty()&&st.peek()<=nums[i])
            {
                st.pop();
            }
            temp[i]=st.isEmpty()?-1:st.peek();
            st.push(nums[i]);
        }
        return temp;
    }
}