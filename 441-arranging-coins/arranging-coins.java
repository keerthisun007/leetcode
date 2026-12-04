class Solution {
    public int arrangeCoins(int n) {
        long left = 1;
        long right = n;
        while(left <= right)
        {
        long mid = left + (right - left )/2;
        long coins = mid * (mid + 1)/2;
            if(coins == n)
            {
                return (int) mid;
            }
            else if(coins < n)
            {
                left = mid +1;
            }
            else
            {
                right = mid -1;
            }
        }
            return (int) right;
        }
}

/*
- Use the mathematical formula to calculate the total coins required for mid rows.
- Binary search can be applied to a range of possible answers, not just sorted arrays.
- When searching for the maximum feasible answer using this binary search structure, return right after the loop ends.
*/




        /*
        brute force:
        int count = 0;
        for(int i=1;i<=n;i++){
            n = n - i;
            count++;
        }
        return count;
    }
}
*/