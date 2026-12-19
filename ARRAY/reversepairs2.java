class Solution {
    public int reversePairs(int[] nums) {
        int ans = 0;
        List<Long> res = new ArrayList<>();
        res.add((long) nums[nums.length - 1] * 2);

        for (int i = nums.length - 2; i >= 0; i--) {
            ans += LessThanx(res, nums[i]);
            update(res, (long) nums[i] * 2);
        }

        return ans;
    }

    private int LessThanx(List<Long> res, long val) {
        if (res.get(0) >= val) {
            return 0;
        }

        if (res.get(res.size() - 1) < val) {
            return res.size();
        }

        int lo = 0, hi = res.size() - 1;

        while (lo < hi) {
            int mid = (lo + hi) / 2;

            if (res.get(mid) < val) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return lo;
    }

    private void update(List<Long> res, long val) {
        int index = Collections.binarySearch(res, val);
        if (index < 0) {
            index = -(index + 1);
        }
        res.add(index, val);
    }
}

//c++ solution

class Solution {
private:
    // Count valid reverse pairs across two sorted halves in O(n)
    int countPairs(vector<int>& a, int low, int mid, int high) {
        int right = mid + 1;
        int left = low;
        int cnt = 0;

        for (; left <= mid; left++) {
            // Use long long to prevent overflow when multiplying by 2
            while (right <= high && a[left] > 2 * (long long)a[right]) {
                right++;
            }
            cnt += right - (mid + 1);
        }
        return cnt;
    }

    // Standard merge step for two sorted halves
    void mergeOneList(vector<int>& a, int low, int mid, int high) {
        int i = low;
        int j = mid + 1;
        int k = 0;
        vector<int> b(high - low + 1);

        while (i <= mid && j <= high) {
            if (a[i] <= a[j]) {
                b[k++] = a[i++];
            } else {
                b[k++] = a[j++];
            }
        }

        while (i <= mid) {
            b[k++] = a[i++];
        }

        while (j <= high) {
            b[k++] = a[j++];
        }

        for (int x = low; x <= high; x++) {
            a[x] = b[x - low];
        }
    }

    // Divide & Conquer recursive Merge Sort
    int recursiveMerge(vector<int>& a, int low, int high) {
        int cnt = 0;
        if (low < high) {
            int mid = low + (high - low) / 2;
            cnt += recursiveMerge(a, low, mid);
            cnt += recursiveMerge(a, mid + 1, high);
            cnt += countPairs(a, low, mid, high);
            mergeOneList(a, low, mid, high);
        }
        return cnt;
    }

    int solve(vector<int>& a, int n) {
        return recursiveMerge(a, 0, n - 1);
    }

public:
    int reversePairs(vector<int>& nums) {
        int n = nums.size();
        return solve(nums, n);
    }
};