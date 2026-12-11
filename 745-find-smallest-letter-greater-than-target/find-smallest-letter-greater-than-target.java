class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int left =0;
        int right = letters.length-1;
        while(left<=right)
        {
            int mid = left +(right - left)/2;
          if(letters[mid]< target || letters[mid] == target)
          {
            left = mid + 1;
          }
          if(letters[mid] > target){
            right = mid -1;
          }
        }
        if(left== letters.length){
            return letters[0];
        }
        return letters[left];
    }
}

/*
Move pointers, don't return inside the loop: If letters[mid] <= target, move left = mid + 1; otherwise, move right = mid - 1.

Find the boundary, not the target: After binary search ends, left points to the first character strictly greater than the target, if one exists.

Handle circular behavior after the loop: If left == letters.length, return letters[0]; otherwise, return letters[left].



KUNAL SOLUTION:
class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < letters[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return letters[start % letters.length];
    }
}

*/