class Solution {
    public int maxProduct(int[] nums) {
        int pre = 1;
        int suf = 1;
        int n = nums.length;
        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (pre == 0) pre = 1;
            if (suf == 0) suf = 1;

            pre *= nums[i];
            suf *= nums[n - 1 - i];

            int keerthi = Math.max(pre, suf);
            ans = Math.max(ans, keerthi);
        }
        return ans;
    }
}
