class Solution {
    public int minimizeMax(int[] nums, int p) {
        int min = Arrays.stream(nums).min().getAsInt();
        int max = Arrays.stream(nums).max().getAsInt();
        int left = 0;
        int right = max - min;
            Arrays.sort(nums);
        while (left < right) {
            int mid = left + (right - left) / 2;
            int count = 0;
            for (int i = 0; i < nums.length-1;) {
                if (nums[i+1] - nums[i] <= mid) {
                    i += 2;
                    count++;
                }
                else{
                    i++;
                }}
                if (count >= p)
                    right = mid;

                else
                    left = mid + 1;
            }
        return left;
    }
}