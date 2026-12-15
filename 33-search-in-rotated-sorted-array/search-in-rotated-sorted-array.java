class Solution {
    public int search(int[] nums, int target) {
        int pivot = findPivot(nums);

        // if you did not find a pivot, it means the array is not rotated
        if (pivot == -1) {
            // just do normal binary search
            return binarySearch(nums, target, 0, nums.length - 1);
        }

        // if pivot is found, you have found 2 ascending sorted arrays
        if (nums[pivot] == target) {
            return pivot;
        }

        if (target >= nums[0]) {
            return binarySearch(nums, target, 0, pivot - 1);
        }

        return binarySearch(nums, target, pivot + 1, nums.length - 1);
    }

    int binarySearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                // ans found
                return mid;
            }
        }
        return -1;
    }

    // this will not work in duplicate values (LeetCode 33 has distinct values)
    public int findPivot(int[] nums) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Case 1: mid is the largest element (drop occurs right after mid)
            if (mid < end && nums[mid] > nums[mid + 1]) {
                return mid;
            }
            // Case 2: mid - 1 is the largest element (drop occurs right before mid)
            if (mid > start && nums[mid] < nums[mid - 1]) {
                return mid - 1;
            }

            // Case 3: Duplicates at start, mid, and end block binary search decision
            if (nums[start] == nums[mid] && nums[mid] == nums[end]) {
                // Before skipping start, check if start is the max pivot
                if (start < end && nums[start] > nums[start + 1]) {
                    return start;
                }
                start++;

                // Before skipping end, check if end - 1 is the max pivot
                if (end > start && nums[end] < nums[end - 1]) {
                    return end - 1;
                }
                end--;
            } 
            // Case 4: Left side is sorted (or mid is greater than start), so pivot is on the right
            else if (nums[start] < nums[mid] || (nums[start] == nums[mid] && nums[mid] > nums[end])) {
                start = mid + 1;
            } 
            // Case 5: Pivot is on the left
            else {
                end = mid - 1;
            }
        }
        return -1; // Array is not rotated
    }
}
