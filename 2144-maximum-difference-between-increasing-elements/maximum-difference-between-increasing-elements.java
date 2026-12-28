class Solution {
    public int maximumDifference(int[] nums) {
        int min = nums[0];
        int maxDif = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
            maxDif = Math.max(maxDif, nums[i] - min);
        }
        if (maxDif == 0){
            return -1;}
        return maxDif;
}}