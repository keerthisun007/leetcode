class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0];
        int b=edges[0][1];
        if(a==edges[1][0] || a==edges[1][1]){
            return a;
        }
        else{
            return b;
        }
     }
}
//         List<Integer> list = new ArrayList<>();
//         for(int[]arr:edges){
//             for(int k:arr){
//                 list.add(k);
//             }
//         }
//          Set<Integer> seen = new HashSet<>();
//         for (int num : list) {
//             // seen.add(num) returns false if num is already in the set
//             if (!seen.add(num)) {
//                 return num; 
//             }
//         }
//         return 0;
//     }
// }