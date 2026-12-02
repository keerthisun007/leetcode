class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for(int i=0;i<n;i++)
        {
            nums1[i+ m]=nums2[i];
        }
        Arrays.sort(nums1);
    }
}

/*
Copy all n elements from nums2 into the reserved positions of nums1 using nums1[i + m] = nums2[i].
Use Arrays.sort(nums1) to arrange all the elements in ascending order.
Since nums1 is modified directly, there is no need to create a new array or return anything.

*/