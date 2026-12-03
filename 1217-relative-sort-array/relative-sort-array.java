class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int result[] = new int[arr1.length];
        int index = 0;
        for (int k : arr1) {
            map.put(k, map.getOrDefault(k, 0) + 1);
        }
        for (int k : arr2) {
            int freq = map.get(k);
            for (int i = 0 ; i < freq; i++) {
                result[index++] = k;
                map.remove(k);
            }
        }
        int keerthi = index;
        for(int k : arr1){
            if (map.containsKey(k)){
            int freq = map.get(k);
            result[index++]= k;
        }
        }
        Arrays.sort(result,keerthi,result.length);
        return result;
    }
}

/*
Store each element's frequency in a HashMap, then insert the actual element k exactly freq times in arr2 order, keeping index outside the loops to avoid overwriting.

Remove processed keys using map.remove(k) and use map.containsKey(k) while traversing arr1 again to insert remaining elements without causing a NullPointerException.

Save the starting index of the remaining elements before inserting them, then use Arrays.sort(result, keerthi, result.length) to sort only that portion without disturbing the relative order.

*/