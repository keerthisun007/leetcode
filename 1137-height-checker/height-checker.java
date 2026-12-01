class Solution {
    public int heightChecker(int[] heights) {
        int[]arr= new int[heights.length];
       for(int i=0;i<heights.length;i++) {
        arr[i]=heights[i];
       }

       for(int i=1;i<heights.length;i++) 
    {
        int j = i-1;
        int key = heights[i];
        while(j>=0 && key<heights[j])
        {
            heights[j+1]=heights[j];
            j--;
        
        heights[j+1]=key;}
    }
    int count=0;
    for(int i=0;i<heights.length;i++)
    {
        if(heights[i]!=arr[i])
        {
            count++;
        }
    }
    return count;
    }
}