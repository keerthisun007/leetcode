class Solution {
    public int findCenter(int[][] edges) {
        List<Integer> list = new ArrayList<>();
        for(int[]arr:edges){
            for(int k:arr){
                list.add(k);
            }
        }
         Set<Integer> seen = new HashSet<>();
        for (int num : list) {
            // seen.add(num) returns false if num is already in the set
            if (!seen.add(num)) {
                return num; 
            }
        }
        return 0;
    }
}