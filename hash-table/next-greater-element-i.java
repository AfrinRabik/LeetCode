class Solution
 {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums2.length;
        Stack<Integer> st=new Stack<>();
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty()&&st.peek()<=nums2[i])
            {
                st.pop();
            }
            hm.put(nums2[i],st.isEmpty()?-1:st.peek());
            st.push(nums2[i]);
        }
        int temp[]=new int[nums1.length];
        for(int i=0;i<nums1.length;i++)
        {
            temp[i]=hm.get(nums1[i]);
        }

return temp;
}
}