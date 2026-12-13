/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int peak = keerthi(mountainArr);
        int first = binary(mountainArr, 0, peak - 1,target);
        if (first == -1) {
            int second = binary(mountainArr, peak, mountainArr.length() - 1,target);
            return second;
        } else {
            return first;
        }
    }
//Order-agnostic binary search
     int binary(MountainArray arr, int start, int end, int x) {

        // Checking the sorted order of the given array
        boolean isAsc = arr.get(start) <arr.get(end);
        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Check if x is present at mid
            if (arr.get(mid) == x)
                return mid;

            // Ascending order
            if (isAsc == true) {
                if (arr.get(mid) < x)
                    start = mid + 1;
                else
                    end = mid - 1;
            }
            else {
                //desending order
                if (arr.get(mid) > x)
                    start = mid + 1;
                else
                    end = mid - 1;
            }
        }
        return -1;
    }


// find peak element
    public int keerthi(MountainArray arr) {
        int left = 0;
        int right = arr.length() - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) > arr.get(mid + 1)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}

/*
1. MountainArray syntax: Use arr.get(index) instead of arr[index] and arr.length() instead of arr.length, because MountainArray is an interface.
2. Peak finding: Use while (left < right); if arr.get(mid) > arr.get(mid + 1), set right = mid because mid could be the peak; otherwise, set left = mid + 1.
3. Order-agnostic binary search: Search the increasing portion (0 to peak - 1) first to obtain the minimum index; if not found, search the decreasing portion (peak to length() - 1) by reversing the normal binary search comparison logic.
*/