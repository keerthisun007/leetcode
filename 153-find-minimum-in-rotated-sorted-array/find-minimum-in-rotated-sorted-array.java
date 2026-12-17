class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        while(left<right){
            int mid= left+(right-left)/2;
            if(nums[mid]<=nums[right]){
                right = mid;
            }
            else{
                left = mid+1;
            }
            if(mid<right && nums[mid]>nums[mid+1]){
                return nums[mid+1];
            }
        }
        return nums[left];
        //return nums[right];
    }
}
/*
1. Search direction: If nums[mid] <= nums[right], the minimum lies at mid or to its left, so use right = mid; otherwise, use left = mid + 1.
2. Boundary handling: Use right = mid instead of mid - 1 because mid itself could be the minimum; use while(left < right) to avoid an infinite loop.
3. Return value: When left == right, only the minimum element remains, so return nums[left]; the additional if(mid < right && nums[mid] > nums[mid+1]) condition is unnecessary.
*/