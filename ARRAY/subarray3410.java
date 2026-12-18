import java.util.HashMap;
import java.util.Map;

class Solution {
    public long maxSubarraySum(int[] nums) {
        Map<Integer, Long> map = new HashMap<>();
        map.put(0, 0L);

        long result = Long.MIN_VALUE;
        long prefixSum = 0;
        long lowest = 0;
        for (int num : nums) {
            prefixSum += num;
            result = Math.max(result, prefixSum - lowest);
            if (num < 0) {
                map.put(num, num + Math.min(map.getOrDefault(num, 0L), map.get(0)));
                lowest = Math.min(lowest, map.get(num));
            }
            long negativePrefixSum = map.get(0);
            map.put(0, Math.min(negativePrefixSum, prefixSum));
            lowest = Math.min(lowest, negativePrefixSum);
        }
        return result;
    }
}
// c++ solution

class Solution {
    struct SegmentTree {
        struct Node {
            long long maxSum;    // Maximum subarray sum in the range
            long long totalSum;  // Total sum of the range
            long long prefixSum; // Maximum prefix sum in the range
            long long suffixSum; // Maximum suffix sum in the range

            Node() : maxSum(LLONG_MIN), totalSum(0), prefixSum(LLONG_MIN), suffixSum(LLONG_MIN) {}
        };

        int n;
        vector<Node> tree;

        SegmentTree(int size) {
            n = size;
            tree.resize(4 * n);
        }

        Node merge(const Node& left, const Node& right) {
            Node result;
            result.totalSum = left.totalSum + right.totalSum;
            result.prefixSum = max(left.prefixSum, left.totalSum + right.prefixSum);
            result.suffixSum = max(right.suffixSum, right.totalSum + left.suffixSum);
            result.maxSum = max({left.maxSum, right.maxSum, left.suffixSum + right.prefixSum});
            return result;
        }

        void build(const vector<int>& nums, int node, int start, int end) {
            if (start == end) {
                // Leaf node
                tree[node].maxSum = nums[start];
                tree[node].totalSum = nums[start];
                tree[node].prefixSum = nums[start];
                tree[node].suffixSum = nums[start];
            } else {
                int mid = (start + end) / 2;
                build(nums, 2 * node, start, mid);
                build(nums, 2 * node + 1, mid + 1, end);
                tree[node] = merge(tree[2 * node], tree[2 * node + 1]);
            }
        }

        void update(int node, int start, int end, int idx, int value) {
            if (start == end) {
                // Update leaf node
                tree[node].maxSum = value;
                tree[node].totalSum = value;
                tree[node].prefixSum = value;
                tree[node].suffixSum = value;
            } else {
                int mid = (start + end) / 2;
                if (idx <= mid) {
                    update(2 * node, start, mid, idx, value);
                } else {
                    update(2 * node + 1, mid + 1, end, idx, value);
                }
                tree[node] = merge(tree[2 * node], tree[2 * node + 1]);
            }
        }

        Node query(int node, int start, int end, int l, int r) {
            if (r < start || l > end) {
                // Out of range, return neutral element
                return Node();
            }
            if (l <= start && end <= r) {
                // Fully in range
                return tree[node];
            }
            int mid = (start + end) / 2;
            Node left = query(2 * node, start, mid, l, r);
            Node right = query(2 * node + 1, mid + 1, end, l, r);
            return merge(left, right);
        }

        long long maxSubarraySum(int l, int r) {
            Node result = query(1, 0, n - 1, l, r);
            return result.maxSum;
        }

        void build(const vector<int>& nums) {
            build(nums, 1, 0, n - 1);
        }

        void update(int idx, int value) {
            update(1, 0, n - 1, idx, value);
        }
    };

public:
    long long maxSubarraySum(vector<int>& nums) {
        int n = nums.size();
        

        unordered_map<int, vector<int>> valueIndices;
        int curr = INT_MIN;        
        for (int i = 0; i < n; ++i) {
            curr = max(curr, nums[i]);
            valueIndices[nums[i]].push_back(i);
        }

        if (curr <= 0) {
            return curr; 
        }

        
        SegmentTree segTree(n);
        segTree.build(nums);
        long long maxSum = segTree.maxSubarraySum(0, n - 1); // No removal case
        for (const auto& [value, indices] : valueIndices) {
            for (int idx : indices) {
                segTree.update(idx,0);
            }
            maxSum = max(maxSum, segTree.maxSubarraySum(0, n - 1));
            for (int idx : indices) {
                segTree.update(idx, nums[idx]);
            }
        }

        return maxSum;
    }
};

