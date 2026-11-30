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


class Solution {
public:
    int maximumValue(vector<string>& strs) {
        int maxVal = INT_MIN;
        int n = strs.size();
        for (int i = 0; i < n; i++) {
            bool containsChar = false;
            int idx = 0;
            int m = strs[i].size();
            while (idx < m) {
                if (strs[i][idx] >= 'a' && strs[i][idx] <= 'z')
                    containsChar = true;
                idx++;
            }
            if (containsChar)
                maxVal = max(maxVal, m);
            else {
                int x = stoi(strs[i]);
                maxVal = max(maxVal, x);
            }
        }

        return maxVal;
    }
};