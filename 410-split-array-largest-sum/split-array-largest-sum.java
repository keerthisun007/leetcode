class Solution {
    public int splitArray(int[] nums, int k) {
       if(k==1){
         int a=Arrays.stream(nums).sum();
         return a;
       } 
       if(k==nums.length){
        int a=Arrays.stream(nums).max().getAsInt();;
        return a;
       } 
       int left = Arrays.stream(nums).max().getAsInt();
       int right = Arrays.stream(nums).sum();
       while(left<=right){
        int mid = left + (right - left)/2;
        int sum =0;
        int count = 1;
        for(int p:nums){
            sum+=p;
            if(sum>mid){
                count++;
                sum = p;
            }
        }
            if (count <= k) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
    
