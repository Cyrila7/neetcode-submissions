class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] tCount = new int[128];  // how many of each char t needs
        int[] sCount = new int[128];  // how many of each char is in our current window
        for (char c : t.toCharArray()) {
            tCount[c]++;
        }

        int left = 0;
        int have = 0;              // how many characters we've matched so far
        int need = t.length();     // total characters we need to match (with duplicates)
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            sCount[c]++;

            // only count it toward "have" if it's needed AND we haven't over-collected it
            if (tCount[c] > 0 && sCount[c] <= tCount[c]) {
                have++;
            }

            // once window is fully valid, shrink from the left as much as possible
            while (have == need) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                sCount[leftChar]--;
                if (tCount[leftChar] > 0 && sCount[leftChar] < tCount[leftChar]) {
                    have--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}