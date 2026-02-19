class Solution {
    public int countBinarySubstrings(String s) {
        int res = 0;
        int cur = s.charAt(0) - '0';

        int zeroes = cur == 0 ? 1 : 0;
        int ones = cur == 1 ? 1 : 0;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                zeroes += s.charAt(i) - '0' == 0 ? 1 : 0;
                ones += s.charAt(i) - '0' == 1 ? 1 : 0;
            } else {
                res += Math.min(ones, zeroes);
                if (s.charAt(i) == '0') {
                    zeroes = 1;
                } else ones = 1;
            }


        }
        res += Math.min(ones, zeroes);
        return res;
    }
}