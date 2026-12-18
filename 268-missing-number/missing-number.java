class Solution {
    public int missingNumber(int[] nums) {
        int max=nums.length;
        int nsum=max*(max+1)/2;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }
        return nsum-sum;
    }
}