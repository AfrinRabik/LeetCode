class Solution 
{
    public int sum(int num1, int num2)
    {
        int s1=num1+num2;
        return s1;
    }
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int num1=in.nextInt();
        int num2=in.nextInt();
        Solution obj=new Solution();
        obj.sum(num1,num2);

    }
}