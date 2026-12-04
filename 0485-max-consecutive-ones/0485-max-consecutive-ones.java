
class Solution {
    public int findMaxConsecutiveOnes(int[] heights) {
        int count = 0;
        int max = 0;

        for (int i = 0; i < heights.length; i++) {
            if (heights[i] == 1) {
                count++;

                if (count > max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }

        return max;
    }
}
