class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] current = nums.clone();

        for (int step = 0; step < k; step++) {
            int[] updated = new int[n];
            for (int i = 0; i < n; i++) {
                int val = current[i];
                if (i > 0 && current[i] > current[i - 1]) {
                    val += 1;
                }
                if (i < n - 1 && current[i] <= current[i + 1]) {
                    val -= 1;
                }
                updated[i] = val;
            }
            current = updated;
        }

        return current;
    }
}