class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] tCount = new int[128];
        int[] sCount = new int[128];

        for (char c : t.toCharArray()) {
            tCount[c]++;
        }

        int left = 0;
        int have = 0;
        int need = t.length();

        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            sCount[c]++;

            if (tCount[c] > 0 && sCount[c] <= tCount[c]) {
                have++;
            }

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