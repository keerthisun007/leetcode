class Solution {
    public int minimumOperations(int[] nums) {
        int count = 0;
        Arrays.sort(nums);
        for (int k : nums) {
            if (k % 3 == 0) {
                continue;
            }
            if (k % 3 != 0) {
                int g = k - 1;
                if (g % 3 == 0) {
                    count++;
                    continue;
                }
            }
            if (k % 3 != 0) {
                int h = k + 1;
                if (h % 3 == 0) {
                    count++;
                    continue;
                }
            }
        }
        return count;
    }
}