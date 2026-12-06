class Solution {
    public int singleNonDuplicate(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (mid % 2 != 0) {
                mid = mid - 1;
            }
            if ( nums[mid] == nums[mid + 1]) {
                left = mid + 2;
            }
            if ( nums[mid] != nums[mid + 1]) {
                right = mid;
            }
        }
        return nums[left];
    }
}
/*
Index, not value: The single element always occurs at an even index; pairs follow even–odd indices before it and odd–even indices after it.

Search direction: Convert mid to even; if nums[mid] == nums[mid+1], use left = mid+2 to skip the pair; otherwise, use right = mid because mid could be the answer.

Boundary handling: Use while(left < right) to avoid out-of-bounds access and return nums[left] when both pointers meet.
*/