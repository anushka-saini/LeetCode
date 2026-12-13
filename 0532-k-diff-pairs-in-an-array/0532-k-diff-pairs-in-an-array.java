class Solution {
    public int findPairs(int[] nums, int k) {
        if (k < 0) {
            return 0;
        }

        Map<Integer, Integer> counts = new HashMap<>();
        for (int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        int pairs = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int num = entry.getKey();
            int count = entry.getValue();

            if (k == 0) {
                if (count > 1) {
                    pairs++;
                }
            } else {
                if (counts.containsKey(num + k)) {
                    pairs++;
                }
            }
        }

        return pairs;
    }
}