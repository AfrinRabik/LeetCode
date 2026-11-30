class Solution 
{
    public String reverseWords(String s) 
    {
        String str[]=s.trim().split("\\s+");
        for(int i=0;i<str.length;i++)
        {
            
           
            char ch[]=str[i].toCharArray();
            int left=0;
            int right=ch.length-1;
            while(left<right)
            {
                char temp1=ch[left];
                ch[left]=ch[right];
                ch[right]=temp1;
                left++;
                right--;
            }
            str[i]=new String(ch);

        }
        String res="";
        for(int i=0;i<str.length;i++)
        {
            if(i<str.length-1)
            {
            res+=str[i]+" ";
            }else
            {
                res+=str[i];
            }
        }
        return res;
    }
}