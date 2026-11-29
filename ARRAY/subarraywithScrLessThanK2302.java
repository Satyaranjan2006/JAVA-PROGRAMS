// The score of a subarray is its sum multiplied by its length.
// We need to count non-empty subarrays whose score is strictly less than k.

// n is the length of nums.

// t stores the total number of non-empty subarrays.
// For an array of length n, the total number of subarrays is n * (n + 1) / 2.

// gK stores the number of subarrays whose score is greater than or equal to k.
// We count these invalid subarrays and subtract them from the total.

// sum stores the sum of the current sliding window nums[l...r].
// l is the left boundary of the window.
// r is the right boundary of the window.

// Expand the window by moving r from left to right.

// Include nums[r] in the current window sum.

// Calculate the score of the current window.
// The window length is r - l + 1.

// While the current window's score is greater than or equal to k,
// the current window is invalid because the problem requires score < k.

// For every invalid window ending at index r, count all subarrays
// that start at index l or any index to its right and end at r,
// as long as their scores are also greater than or equal to k.
//
// Since nums contains only positive integers, removing elements from
// the left decreases the sum and the length, but we must be careful:
// the subarrays counted here are those starting at l and ending at
// any index from r through n - 1.
//
// Therefore, gK += (n - r) counts the invalid subarrays that start
// at the current left boundary l and end at r or any later index.
// This counting relies on the positive-array sliding-window property:
// if a subarray has score >= k, extending it to the right cannot
// decrease its score.

// Remove nums[l] from the current window sum.
// Move l forward to consider a smaller window.

// Recalculate the score after shrinking the window.

// Once the score becomes less than k, the current window is valid.
// Move r forward to process the next element.

// After processing all right boundaries, t - gK gives the number
// of subarrays whose score is strictly less than k.
class Solution {
    public long countSubarrays(int[] nums, long k) {
        int n = nums.length;

        long t = (long)n * (n + 1) / 2L;

        long gK = 0L;
        long sum = 0L;
        int l = 0 , r = 0;

        while(r < n){
            sum += (long)nums[r];
            long score = sum * (1L + r - l);

            while(score >= k && l <= r) {
                gK += (n - r);
                sum -= nums[l];
                l++;
                score = sum * (1L + r - l);
            }

            r++;
        }

        return t - gK;
    }
}
// c++ slution

 class Solution {
public:
    long long countSubarrays(vector<int>& nums, long long k) {
        long long ans = 0;
        int start = 0, n = nums.size();

        long long sum = 0, length = 0, curr = 0;

        for(int i = 0; i < n; i++){
            sum += nums[i];
            length++;
            curr = sum * length;

            while(start <= i && curr >= k){
                sum -= nums[start];
                length--;
                curr = sum * length;
                start ++;
            }

            ans += i - start + 1;
        }
        return ans;
    }
};