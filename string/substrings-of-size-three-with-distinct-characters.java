class Solution {
    public int countGoodSubstrings(String s) {
       
        int n=s.length();
        int left=0;
       HashMap<Character,Integer> map=new HashMap<>();int count=0;
        for(int right=0;right<s.length();right++)
        {
            char ch=s.charAt(right);
            map.put(ch,map.getOrDefault(ch,0)+1);

            if(right-left+1>3)
            {
                char c=s.charAt(left);
                map.put(c,map.get(c)-1);
                if(map.get(c)==0)
                {
                    map.remove(c);
                }
                left++;
            }
            if(right-left+1==3)
            {
            if(map.size()==3)
            {
                count++;
            }
        }
        }
        return count;
    }
}