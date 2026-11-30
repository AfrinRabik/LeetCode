class Solution
 {
    public int reverse(int x) 
    {
        int r=0,s=0;
        while(x!=0)
        {
            r=x%10;
            if(s>Integer.MAX_VALUE/10||s<Integer.MIN_VALUE/10)
            {
                return 0;
            }
            s=(s*10)+r;
            
            x=x/10;
        }
       
       return s;
       
    }
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int x=in.nextInt();
       Solution obj=new Solution();
        obj.reverse(x);
    }
}