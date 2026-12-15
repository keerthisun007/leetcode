class Solution {
    public boolean search(int[] nums, int target) {
        int max=pivot(nums);
        if(max==-1){
        return keerthi(nums,0,nums.length-1,target);

        }
        if(target==nums[max]){
            return true;
        }
        if(target>=nums[0]){
        return keerthi(nums,0,max-1,target);

        }
        return keerthi(nums,max+1,nums.length-1,target);

    }



        public int pivot(int[]arr){
        int start =0;
        int end = arr.length - 1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(mid<end && arr[mid]>arr[mid+1]){
                return mid;
            }
            if( mid>start && arr[mid]<arr[mid-1] ){
                return mid-1;
            }
            if(arr[mid]==arr[start] && arr[mid]== arr[end]){
                if( start < end && arr[start]>arr[start+1]){
                    return start;
                }
                start++;
                if(end>start && arr[end]<arr[end-1]){
                    return end-1;
                }
                end--;
            }
            else if(arr[start]<arr[mid] || arr[start]==arr[mid] && arr[mid]>arr[end]){
                start = mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return -1;
        }
        public boolean keerthi(int []arr,int start,int end,int target){
            while(start<=end){
                int mid= start +(end-start)/2;
                if(arr[mid]==target){
                    return true;
                }
                if(arr[mid]<target){
                    start = mid+1;
                }
                else{
                    end = mid -1;
                }
            }
            return false;
        }
}