class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] >= nums[left]) {
                if (nums[mid] > target && nums[left] <= target) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            if (nums[mid] <= nums[right]) {
                if (nums[mid] < target && nums[right] >= target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}

/*
Identify the sorted half: Use nums[left] <= nums[mid] to identify the sorted left half; otherwise, the right half is sorted.

Check both boundaries: If the target lies within the sorted half's range, search that half; otherwise, search the opposite half. Never decide direction using nums[mid] alone.

Handle boundaries correctly: Use while (left <= right), return mid when found, and -1 otherwise. Prefer if-else for checking the two halves to avoid unnecessary checks after updating pointers.

*/