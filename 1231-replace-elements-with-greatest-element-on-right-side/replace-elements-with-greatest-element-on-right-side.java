class Solution {
    public int[] replaceElements(int[] arr) {
        int[] nums = new int[arr.length];
         int maxRight = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            int current = arr[i];
            arr[i] = maxRight;
            maxRight = Math.max(maxRight, current);
        }
        return arr;
    }
}
