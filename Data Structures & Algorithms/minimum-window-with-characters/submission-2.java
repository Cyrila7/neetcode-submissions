class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        int[] tCount = new int[128]; // using 128 for uppercase + lowercase
        int[] windowCount = new int[128];

        // Count frequencies in t
        for (char c : t.toCharArray()) {
            tCount[c]++;
        }

        int left = 0;
        int have = 0;          // chars in window that satisfy t's requirement
        int need = t.length(); // total chars we need to satisfy
        int resLen = Integer.MAX_VALUE;
        int resLeft = 0;

        for (int right = 0; right < s.length(); right++) {
            // Expand window
            char c = s.charAt(right);
            windowCount[c]++;

            // Does this char help satisfy t?
            if (tCount[c] > 0 && windowCount[c] <= tCount[c]) {
                have++;
            }

            // Shrink window from left while valid
            while (have == need) {
                // Update result if this window is smaller
                if (right - left + 1 < resLen) {
                    resLen = right - left + 1;
                    resLeft = left;
                }

                // Remove leftmost char
                char leftChar = s.charAt(left);
                windowCount[leftChar]--;
                if (tCount[leftChar] > 0 && windowCount[leftChar] < tCount[leftChar]) {
                    have--;
                }
                left++;
            }
        }

        return resLen == Integer.MAX_VALUE ? "" : s.substring(resLeft, resLeft + resLen);
    }
}