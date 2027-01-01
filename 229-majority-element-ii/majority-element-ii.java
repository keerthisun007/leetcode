import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> freq = new HashMap<>();
        
        for (int i : nums) {
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }
        
        List<Integer> ans = new ArrayList<>();
        
        for (Map.Entry<Integer, Integer> it : freq.entrySet()) {
            if (it.getValue() > n / 3) {
                ans.add(it.getKey());
            }
        }
        
        return ans;
    }
}
