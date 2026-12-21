class Solution {
    public int minimizeMax(int[] nums, int p) {
        int min = Arrays.stream(nums).min().getAsInt();
        int max = Arrays.stream(nums).max().getAsInt();
        int left = 0;
        int right = max - min;
            Arrays.sort(nums);
        while (left < right) {
            int mid = left + (right - left) / 2;
            int count = 0;
            for (int i = 0; i < nums.length-1;) {
                if (nums[i+1] - nums[i] <= mid) {
                    i += 2;
                    count++;
                }
                else{
                    i++;
                }}
                if (count >= p)   //atleast //same as 2560
                    right = mid;

                else
                    left = mid + 1;
            }
        return left;
    }
}

/*
1. Search space: Sort the array only once, and initialize left = 0, right = max - min because binary search is performed on possible differences, not array elements.
2. Pair formation: Use i < nums.length - 1 to avoid out-of-bounds access; if nums[i+1] - nums[i] <= mid, increment count and move i += 2 to avoid reusing elements; otherwise, move i++.
3. Binary search: Compare count >= p only after completing the for loop; if true, use right = mid because mid could be the minimum valid answer, otherwise use left = mid + 1. With while(left < right), return left when both pointers meet.

if while(left<=right) ---> right = mid-1;
*/