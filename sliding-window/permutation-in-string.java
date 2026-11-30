class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k=s1.length();
        int left=0;
        int f1[]=new int[26];
        int f2[]=new int[26];
        if(s1.length()>s2.length())
        {
            return false;
        }
       for(char c:s1.toCharArray())
       {
        f1[c-'a']++;

       }

       for(int i=0;i<k;i++)
       {
        f2[s2.charAt(i)-'a']++;
       }
       if(Arrays.equals(f1,f2))
       {
        return true;
       }
       for(int right=k;right<s2.length();right++)
       {
            f2[s2.charAt(right-k)-'a']--;
            f2[s2.charAt(right)-'a']++;
            
            if(Arrays.equals(f1,f2))
            {
                return true;
            }
       }
return false;
    }
}