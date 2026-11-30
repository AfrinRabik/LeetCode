class Solution
 {
    public int subtractProductAndSum(int n)
    { 
        int s=0,p=1;
        while(n!=0)
        {
            int r=n%10;
            s=s+r;
            p=p*r;
            n=n/10;
        }    
        int diff=p-s;
        // System.out.println(diff);
        return diff;


    }
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        Solution obj=new Solution();
        obj.subtractProductAndSum(n);
    }
}