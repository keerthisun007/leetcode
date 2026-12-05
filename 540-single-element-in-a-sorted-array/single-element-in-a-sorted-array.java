class Solution {
    public int singleNonDuplicate(int[] nums) {
        int s=0;
        for(int k:nums){
            s^=k;
        }
        return s;
    }
}