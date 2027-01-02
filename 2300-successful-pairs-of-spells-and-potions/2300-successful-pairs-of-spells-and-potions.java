class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        Arrays.sort(potions);
        int n = spells.length;
        int m = potions.length;
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            long minPotion = (success + spells[i] - 1) / spells[i];
            int left = 0;
            int right = m;

            while (left < right) {
                int mid = left + (right - left) / 2;
                if (potions[mid] < minPotion) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }

            result[i] = m - left;
        }

        return result;
    }
}