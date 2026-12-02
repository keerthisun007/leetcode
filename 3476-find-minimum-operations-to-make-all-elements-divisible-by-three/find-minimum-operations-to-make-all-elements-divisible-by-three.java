class Solution {
    public int minimumOperations(int[] nums) {
        int count = 0;
        for (int k : nums) {
            if (k % 3 == 0) {
                continue;
            }
            if (k % 3 != 0) {
                int g = k - 1;
                if (g % 3 == 0) {
                    count++;
                    continue;
                }
            }
            if (k % 3 != 0) {
                int h = k + 1;
                if (h % 3 == 0) {
                    count++;
                    continue;
                }
            }
        }
        return count;
    }
}

/*
Traverse the array and skip elements that are already divisible by 3.

For non-divisible elements, check k - 1 and k + 1 using separate variables without modifying the original value of k.

Increment count whenever either operation makes the element divisible by 3, and return the total minimum operations.

*/