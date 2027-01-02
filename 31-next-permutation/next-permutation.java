class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = -1;
        int index = 0;
        for (int i = nums.length - 1; i > 0; i--) {
            if (nums[i] > nums[i - 1]) {
                pivot = nums[i-1];
                index = i-1;
                break;
            }
        }
        if (pivot == -1) {
            Arrays.sort(nums);
            return;
        }
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] > pivot) {
                int replace = nums[i];
                nums[i] = pivot;
                nums[index] = replace;
                break;
            }
        }
        Arrays.sort(nums,index+1,nums.length);
    }
}