class Solution {
    public boolean isUgly(int n) {
        if (n <= 0) return false; // ugly numbers are positive only
        
        while (n % 2 == 0) n /= 2;
        while (n % 3 == 0) n /= 3;
        while (n % 5 == 0) n /= 5;

        return n == 1;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Solution obj = new Solution();
        System.out.println(obj.isUgly(n));
    }
}
