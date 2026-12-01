class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer, Integer> freqMap = new HashMap<>();
       for(int num : nums) {
        freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
       }

       List<Integer> sorted = new ArrayList<>(freqMap.keySet());
       sorted.sort((a,b) -> freqMap.get(b) - freqMap.get(a));

       int[] results = new int[k];
       for(int i = 0; i < k; i++) {
        results[i] = sorted.get(i);
       }
       return results;

    }
}
