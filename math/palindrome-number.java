class Solution
 {
    public boolean isPalindrome(int x) 
    { int r=0,n1=x,s=0;
    if(x<0)
    {
        return false;
    }
     while(x!=0)
     {
        r=x%10;
        s=(s*10)+r;
       x=x/10;
     }
     if(n1==s)
     return true;
     else
     return false;
    }
  public static void main(String[] args)
  {
     Scanner in=new Scanner(System.in);
     int x=in.nextInt();
     Solution obj=new Solution();
     obj.isPalindrome(x);
  }
}