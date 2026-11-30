class Solution
 {
    public int smallestEvenMultiple(int n) 
    { int min=Integer.MAX_VALUE;
        for(int i=1;i<=n;i++)
        {
            if(n%2==0)
            {
              return n;
            }
            
        }
       return n*2;
    }
}