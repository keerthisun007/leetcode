class Solution {
    public int maximumCandies(int[] candies, long k) {
        int left = 1;
        int right = Arrays.stream(candies).max().getAsInt();
        while(left<=right){
            int mid = left+(right-left)/2;
            long sum=0;
            for(int d:candies){
                int s=d/mid;
                sum+=s;
            }
            if(sum>=k){
                left= mid+1;
            }
            else{
                right = mid-1;
            }
        }
        return right;
    }
}
/*
1. Search space: Set left = 1 and right = max(candies) because mid represents candies per child; different piles cannot be combined.
2. Search direction: Calculate the number of children satisfied using sum += d / mid; if sum >= k, move left = mid + 1 to maximize candies, otherwise move right = mid - 1.
3. Return value and overflow: Return right because it represents the maximum valid answer (or 0 if impossible), and use long sum to prevent integer overflow.
*/