class Solution 
{
    public boolean wordPattern(String pattern, String s) 
    {
      
      String arr[]=s.split(" ");
      if(pattern.length()!=arr.length) return false;
      HashMap<Character, String> h1=new HashMap<>();
      HashMap<String,Character> h2=new HashMap<>();
      for(int i=0;i<pattern.length();i++)
      {
        char ch=pattern.charAt(i);
        String w=arr[i];
        if(h1.containsKey(ch))
        {
            if(!h1.get(ch).equals(w))
            
                return false;
            
        }
        else
        {
            h1.put(ch,w);
        }
        if(h2.containsKey(w))
        {
            if(!h2.get(w).equals(ch))
            
                return false;
            
        }
        else
        {
            h2.put(w,ch);
        }

      }
      return true;
    }
}