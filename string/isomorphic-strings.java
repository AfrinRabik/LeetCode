class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> m1=new HashMap<>();
        HashMap<Character,Character> m2=new HashMap<>();
        boolean valid=true;
        for(int i=0;i<s.length();i++)
        {
             char c1=s.charAt(i);
             char c2=t.charAt(i);
                if(m1.containsKey(c1))
                {
                    if(m1.get(c1)!=c2)
                    {
                        valid=false;
                        break;
                    }
                }
                else
                {
                    m1.put(c1,c2);
                }
            m1.put(c1,c2);
            if(m2.containsKey(c2))
            {
                if(m2.get(c2)!=c1)
                {
                    valid=false;
                    break;
                }
            }
            else
            {
                m2.put(c2,c1);
            }
            m2.put(c2,c1);
        }
        if(valid)
        {
            return true;
        }
      return false;
        
    }
}