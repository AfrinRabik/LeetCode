class Solution 
{
    public boolean isHappy(int n) 
    {  
        int r=0;int s=0;
        while(n!=1&&n!=4)
        {
            s=0;
            while(n!=0)
            {
                r=n%10;
                s=s+(r*r);
                n=n/10;
            }
            n=s;
        }
        if(n==1)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}