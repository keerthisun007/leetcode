class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == nums[right]) {
                right--;
            }
            if(nums[mid]<nums[right]){
                right=mid;
            }
            if(nums[mid]>nums[right]){
                left = mid+1;
            }
    }
        return nums[left];
        //return nums[right];
}
}

/*
1. Duplicates: When nums[mid] == nums[right], use right-- because the minimum could be on either side, and removing one duplicate is safe.
2. Search direction: When nums[mid] < nums[right], use right = mid because mid could be the minimum; otherwise, when greater, use left = mid + 1.
3. Boundary and conditions: Use while(left < right) and return nums[left]; importantly, use if–else if–else instead of three independent if statements to prevent multiple pointer updates in one iteration.
*/