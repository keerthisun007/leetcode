class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        for(int i=n/2-1;i>=0;i--)
        {
            heapify(nums,n,i);
        }

        for (int i = n-1;i> 0;i--)
        {
            int keerthi = nums[0];
            nums[0]=nums[i];
            nums[i]= keerthi;
            heapify(nums,i,0);
        }
        return nums;
    }
        public void heapify(int []arr ,int  n ,int  i)
        {
            int largest = i;
            int left = i *2 + 1;
            int right = i * 2 +2;

            if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }
        if(largest != i )
        {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
        heapify(arr,n,largest);
        }
        }
} 
