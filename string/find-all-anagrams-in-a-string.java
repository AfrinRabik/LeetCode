class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> list=new ArrayList<>();
        int k=p.length();
        if(s.length()<k)return list;
        int f1[]=new int[26];
        int f2[]=new int[26];
        for(char c:p.toCharArray())
        {
            f1[c-'a']++;
        }
        for(int right=0;right<k;right++)
        {
            f2[s.charAt(right)-'a']++;
        }
    if(Arrays.equals(f1,f2))
      {
        list.add(0);
        }
      for(int i=k;i<s.length();i++)
      {
        f2[s.charAt(i-k)-'a']--;
        f2[s.charAt(i)-'a']++;
        if(Arrays.equals(f1,f2))
        {
            list.add(i-k+1);
        }
       
      }
       return list;
    }
}