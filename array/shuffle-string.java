class Solution
 {
    public String restoreString(String s, int[] indices) 
    {
        char temp=0;int index=0;
       char t1[]=new char[indices.length];
       char ch[]=s.toCharArray();
       for(int i=0;i<indices.length;i++)
       {
        
        temp=ch[i];
        index=indices[i];
        t1[index]=temp;
        
       }
       return new String(t1);
    }
}