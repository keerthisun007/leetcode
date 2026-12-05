class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] arr = new int[2];
        int left = 0;
        int right = nums.length - 1;
        List<Integer> list = new ArrayList<>();
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                list.add(mid);
                right = mid - 1;

            }
            if (nums[mid] < target) {
                left = mid + 1;
            }
            if (nums[mid] > target) {
                right = mid - 1;
            }

        }
          left = 0;
          right = nums.length - 1;
        while (left <= right) {
           int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                list.add(mid);
                left = mid + 1;

            }
            if (nums[mid] < target) {
                left = mid + 1;
            }
            if (nums[mid] > target) {
                right = mid - 1;
            }
        }

        if (list.isEmpty()) {
            return new int[] { -1, -1 };
        }

        arr[0] = Collections.min(list);
        arr[1] = Collections.max(list);
        return arr;
    }
}