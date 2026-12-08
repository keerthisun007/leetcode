class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = Arrays.stream(weights).max().getAsInt();
        int right = Arrays.stream(weights).sum();
        while (left <= right) {
            int sum = 0;
             int count = 1;
         int mid = left + (right - left) / 2; 
            for (int k : weights) {
                    sum += k;
                if (sum > mid) {
                    count++;
                    sum = k;
                }
            }
            if (count <= days) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}