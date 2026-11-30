class Solution {
    public String toHex(int num) {
        if (num == 0) return "0";

        char[] map = "0123456789abcdef".toCharArray();
        StringBuilder sb = new StringBuilder();

        // process 32-bit integer
        while (num != 0 && sb.length() < 8) {
            sb.append(map[num & 0xf]); // take last 4 bits
            num >>>= 4; // unsigned right shift
        }

        return sb.reverse().toString();
    }
}