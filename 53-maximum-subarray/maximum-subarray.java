class Solution {
    public int maxSubArray(int[] nums) {
        int pre=0;
        int suf=0;
        int n=nums.length;
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(pre<0) pre=0;
            if(suf<0) suf=0;
            pre+=nums[i];
            suf+=nums[n-1-i];
            int keerthi=Math.max(pre,suf);
            ans=Math.max(ans,keerthi);
        }
        return ans;
    }
}