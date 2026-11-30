class Solution 
{
    public int addDigits(int num) 
    {   int r=0;
        
       while(num>=10) 
       {
        int s=0;
       while(num!=0)
        {
            r=num%10;
            s=s+r;
            num=num/10;
        
        }

    num =s;
       }
        return num;
    }
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int num=in.nextInt();
        Solution obj=new Solution();
        obj.addDigits(num);
    }
}