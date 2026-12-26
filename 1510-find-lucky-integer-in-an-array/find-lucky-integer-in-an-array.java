class Solution {
    public int findLucky(int[] arr) {
        int count = 1;
        int keerthi = -1;
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                count++;
            } else {
            if (count == arr[i]) {
                keerthi = count;
            }
                count = 1;
            }
        }
            if (count == arr[arr.length-1]) {
                keerthi = count;
            }
        return keerthi;
    }
}

/*
1. Sort and count: Sort the array to bring identical elements together, initialize count = 1, and increment it for duplicates; reset it to 1 when a new number appears.
2. Store, don't return immediately: When count == arr[i], update keerthi instead of returning immediately, because we need the largest lucky integer. No separate list is necessary.
3. Handle the last group: After the loop, compare count with arr[arr.length-1] because the last group's frequency hasn't been checked; return keerthi, which remains -1 if no lucky integer exists.

*/