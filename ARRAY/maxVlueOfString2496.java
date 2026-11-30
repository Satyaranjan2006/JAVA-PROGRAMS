class Solution {
    public int maximumValue(String[] strs) {
        int max = 0;

        for (String s : strs) {
            boolean onlyLetters = true;
            boolean onlyDigits = true;

            for (char c : s.toCharArray()) {
                if (c >= '0' && c <= '9') {
                    onlyLetters = false;
                }
                if (c >= 'a' && c <= 'z') {
                    onlyDigits = false;
                }
            }

            if (onlyDigits) {
                max = Math.max(max, Integer.parseInt(s));
            }
            else if (onlyLetters || !(onlyLetters && onlyDigits)) {
                max = Math.max(max, s.length());
            }
        }

        return max;
    }
}

// TC: O(n ^ 2), SC: O(1)