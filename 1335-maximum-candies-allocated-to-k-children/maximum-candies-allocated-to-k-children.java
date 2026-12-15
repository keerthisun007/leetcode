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