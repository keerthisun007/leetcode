class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        while(left<right){
            int mid=left+(right-left)/2;
            if(nums[mid]<nums[mid+1]){
                left = mid+1;
            }
            if(nums[mid]>nums[mid+1]){
                right = mid;
            }
        }
        return right;
        //retun left;
    }
}

/*
Any peak is sufficient: Don't find the global maximum. Binary search can work on an unsorted array by observing its slope.

Compare only the right neighbour: If nums[mid] < nums[mid+1], move right (left = mid+1); otherwise, move left (right = mid) because mid itself could be a peak.

Use while(left < right): This prevents index-out-of-bounds errors and infinite loops. When the loop ends, left == right, so returning either gives the peak index.
*/