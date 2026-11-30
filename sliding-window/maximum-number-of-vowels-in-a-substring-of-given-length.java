class Solution {
    public int maxVowels(String s, int k) {
        int left=0;int max=Integer.MIN_VALUE;int count=0;
        for(int right=0;right<s.length();right++)
        {
            char c=s.charAt(right);
             if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
             {
                count++;
             }
             if(right-left+1>k)
             {
                char lc=s.charAt(left);
                if(lc=='a'||lc=='e'||lc=='i'||lc=='o'||lc=='u')
                {
                    count--;
                }
                left++;
             }
             if(right-left+1==k)
             {
                max=Math.max(max,count);
             }
        }
        return max;
    }
}