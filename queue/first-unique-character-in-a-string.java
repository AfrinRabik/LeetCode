class Solution 
{
    public int firstUniqChar(String s) 
    {
    char []ch=s.toCharArray();
    int freq[]=new int[256];
     for(int i=0;i<ch.length;i++)
     {
         freq[ch[i]]++;
     } 
    for(int i=0;i<ch.length;i++)
    {
        if(freq[ch[i]]==1)return i;
    }
    return -1;  
    }
}