class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        for (String p : arr) {
            if (map.get(p) == 1) {
                k--;
            }
            if (k == 0) {
                return p;
            }
        }
        return "";
    }
}

/*
1. Store the frequency of each string in a HashMap using getOrDefault().
2. Traverse the original array again and decrement k whenever a string occurs exactly once.
3. When k == 0, return that string. Otherwise, return "" if there are insufficient distinct strings.
Time Complexity: O(n)
Space Complexity: O(n)
*/