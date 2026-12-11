class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] arr = new int[spells.length];
        Arrays.sort(potions);
        for(int i=0;i<spells.length;i++){
        int left = 0;
        int right = potions.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if ( (long) spells[i] * potions[mid] >= success) {
                right = mid - 1;
             } else {
                left = mid + 1;
            }
        }
        arr[i]=potions.length-left;
        }
        return arr;
}
}
/*
1. Search space: Sort potions and initialize left = 0 and right = potions.length - 1 inside the outer loop because every spell requires a separate binary search.

2. Search direction: If (long) spells[i] * potions[mid] >= success, use right = mid - 1 to find the first successful potion; otherwise, use left = mid + 1. Cast to long to prevent integer overflow.

3. Counting pairs: After binary search, left represents the first successful potion's index, so use arr[i] = potions.length - left instead of counting successful potions individually.
*/