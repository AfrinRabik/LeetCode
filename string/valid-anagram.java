class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c:s.toCharArray())
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        HashMap<Character,Integer> mapi=new HashMap<>();
        for(char c:t.toCharArray())
        {
            mapi.put(c,mapi.getOrDefault(c,0)+1);
        }
        if(map.equals(mapi)) 
        {return true;}
        return false;
    }
}