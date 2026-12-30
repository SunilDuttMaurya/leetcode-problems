import java.util.Arrays;
// Problem 424 leetcode
class Solution {
    public int characterReplacement(String s, int k) {
        int len = s.length();
        int[] hash = new int[26];
        Arrays.fill(hash, 0);
        int l = 0, r = 0;
        int curMax = 0, ans = 0;
        while (r < len) {
            int asci = (int) (s.charAt(r) - 'A');
            hash[asci]++;
            curMax = Math.max(curMax, hash[asci]);
            if (r - l + 1 - curMax > k) {
                hash[(int) (s.charAt(l) - 'A')]--;
                l++;
            }
            ans = Math.max(ans, r - l + 1);
            r++;
        }
        return ans;
    }
}
