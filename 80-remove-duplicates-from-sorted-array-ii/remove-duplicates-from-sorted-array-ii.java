class Solution {
    public int removeDuplicates(int[] arr) {
        int count = 1;
        int k = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                count = 1;
            }
            if (count <= 2) {
                arr[k] = arr[i];
                k++;
            }
        }
        return k;
    }
}

/*
1. Frequency: Initialize count = 1, compare with the previous element, and reset only when a new element appears.
2. In-place modification: Never delete or create another array; overwrite using arr[k] = arr[i] and increment k only when count <= 2.
3. Return value: i reads every element, while k represents both the number of accepted elements and the next writing position; therefore, return k, not arr.length.
*/