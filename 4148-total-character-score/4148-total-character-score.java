class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int score = 0;
        int[] count = new int[26];

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            int index = chars.indexOf(ch);

            if (index != -1 && count[ch - 'a'] < limits[index]) {
                score++;
                count[ch - 'a']++;
            }
        }

        return score;
    }
}