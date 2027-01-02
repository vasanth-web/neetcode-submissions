class Solution {
    public int lengthOfLongestSubstring(String s) {
        boolean[] seen = new boolean[256];

        int left = 0, right = 0, max = 0;
        while (right < s.length()) {
            if (!seen[s.charAt(right)]) {
                seen[s.charAt(right)] = true;
                right++;
                max = Math.max(max, right - left);
            } else {
                seen[s.charAt(left)] = false;
                left++;
            }
        }

        return max;
    }
}
