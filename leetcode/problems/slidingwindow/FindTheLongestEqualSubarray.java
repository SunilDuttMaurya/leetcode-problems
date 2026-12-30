import java.util.Arrays;
import java.util.List;
// Problem no-2831
class Solution {
    public int longestEqualSubarray(List<Integer> nums, int k) {
        int l = 0, r = 0;
        int ans = 0, curMax = 0, len = nums.size();
        int[] hash = new int[len + 1];
        Arrays.fill(hash, 0);
        while (r < len) {
            hash[nums.get(r)]++;
            curMax = Math.max(hash[nums.get(r)], curMax);
            if (r - l + 1 - curMax > k) {
                hash[nums.get(l)]--;
                l++;
            }

            ans = Math.max(r - l + 1, ans);
            r++;
        }
        return curMax;
    }
}
