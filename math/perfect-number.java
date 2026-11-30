class Solution 
{
    public boolean checkPerfectNumber(int num)
    { int sum=0;
     for(int i=1;i<num;i++)
     {
        if(num%i==0)
        {
            sum=sum+i;
            
        }
        
     
     } 
     if(sum==num)
            {
                return true;
            }
    
     return false;
    }
public static void main(String[] args)
{
    Scanner in=new Scanner(System.in);
    int num=in.nextInt();
    Solution obj=new Solution();
    obj.checkPerfectNumber(num);
}
}