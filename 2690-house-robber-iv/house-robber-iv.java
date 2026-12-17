class Solution {
    public int minCapability(int[] nums, int k) {
        int left = java.util.Arrays.stream(nums).min().getAsInt();
        int right = java.util.Arrays.stream(nums).max().getAsInt();

        while (left < right) {
            int mid = left + (right - left) / 2;
            int count = 0;
            for (int i = 0; i < nums.length;) {
                if (nums[i] <= mid) {
                    count++;
                    i += 2;
                } else {
                    i++;
                }
            }
            if (count >= k)
                right = mid;
            else
                left = mid + 1;
        }
        return left;
    }
}
/*
1. Search space: left = min(nums) and right = max(nums) because we are searching for the minimum capability, not an index.
2. Counting: If nums[i] <= mid, increment count and move i += 2 to avoid robbing adjacent houses; otherwise, move i++.
3. Search direction: If count >= k, use right = mid because mid could be the minimum valid answer; otherwise, use left = mid + 1.
- At least → >=
- At most → <=
*/