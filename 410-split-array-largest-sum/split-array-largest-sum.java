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
    
/*
same as 1011
1. Search space: Binary search is performed on possible sums, not indices; left = max(nums) and right = sum(nums) because k represents the required number of subarrays.

2. Counting subarrays: Start with count = 1 and sum = 0; whenever sum > mid, increment count and reset sum = p to start a new subarray.

3. Search direction: If count <= k, try a smaller maximum sum (right = mid - 1); otherwise, increase it (left = mid + 1). Return left as the minimum valid largest sum.
*/