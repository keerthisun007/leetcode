class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = Arrays.stream(piles).max().getAsInt();
        while (left <= right) {
            int mid = left + (right - left) / 2;
            long hour = 0;
            for (int pile : piles) {
                if (pile % mid == 0) {
                    hour += pile / mid;
                } else {
                    hour += (pile / mid) + 1;
                }
            }
            if (hour <= h) {
                right = mid - 1;
            }
            if (hour > h) {
                left = mid + 1;
            }
        }
        return left;
    }
}

/*
//minimum given in question....

Search space: Set left = 1 and right = max(piles) because we are searching for the minimum eating speed, not an array element.

Calculate total hours: Use ceiling division (quotient + 1 if remainder exists), accumulate using hour += instead of =, and use long to prevent overflow.

Search direction: If hour > h, increase speed using left = mid + 1; otherwise, search for a smaller valid speed using right = mid - 1. Finally, return left, which represents the minimum valid speed.
*/