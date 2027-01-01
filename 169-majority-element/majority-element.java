class Solution {
    public int majorityElement(int[] nums) {
       int n=nums.length/2;
       Arrays.sort(nums);
       int count=0;
       if(nums.length==1){
        return nums[0];
       }
       for(int i=0;i<nums.length;i++){
        if(nums[i]==nums[i+1]){
            count++;
        }
        else{
            count=0;
        }
        if(count>=n){
            return nums[i];
        }
       } 
       return 0;
    }
}