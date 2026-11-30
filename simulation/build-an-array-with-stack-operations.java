class Solution 
{
    public List<String> buildArray(int[] target, int n) 
    {
       List<String> s=new ArrayList<>();
       int index=0;
       for(int i=1;i<=n;i++)
       {
        if(index==target.length) break;
        s.add("Push");
        if(i==target[index])
        {
            index++;
        }
        else
        {
            s.add("Pop");
        }
       } 
       return s;
    }
}