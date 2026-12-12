class Solution {
    public boolean validMountainArray(int[] arr) {
        boolean found = true;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                return false;
            }
        }
        int peek = keerthi(arr);
        if (peek == arr.length - 1 || peek == 0) {
            return false;
        }
        for (int i = 0; i < peek - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return false;
            }
        }
        for (int i = peek; i < arr.length - 1; i++) {
            if (arr[i] < arr[i + 1]) {
                return false;
            }
        }
        return found;
    }

    public static int keerthi(int[] arr) {   //returns the peek index
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
        //or return false;
    }
}

/*
1. Peak finding: Use binary search to find a peak index; return false if it is 0 or arr.length - 1, because both slopes must exist.

2. Strict validation: Reject equal adjacent elements and verify that elements strictly increase before the peak (i < peek is the clearer boundary) and strictly decrease after it.

3. Return value: Return false immediately whenever any condition fails; return true only after all validations pass, so the found variable is unnecessary.
*/