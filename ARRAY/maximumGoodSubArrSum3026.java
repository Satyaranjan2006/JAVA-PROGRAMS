class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;

        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long max = Long.MIN_VALUE;

        // value -> index having minimum prefix[index]
        Map<Long, Integer> mpp = new HashMap<>();

        for (int i = 0; i < n; i++) {

            long value = nums[i];

            // nums[l] = nums[i] + k
            long opt1 = value + k;

            // nums[l] = nums[i] - k
            long opt2 = value - k;

            // Check nums[i] + k
            if (mpp.containsKey(opt1)) {
                int idx = mpp.get(opt1);
                max = Math.max(max, prefix[i + 1] - prefix[idx]);
            }

            // Check nums[i] - k
            if (mpp.containsKey(opt2)) {
                int idx = mpp.get(opt2);
                max = Math.max(max, prefix[i + 1] - prefix[idx]);
            }

            // Store the index having the minimum prefix sum
            if (!mpp.containsKey(value) ||
                prefix[mpp.get(value)] > prefix[i]) {
                mpp.put(value, i);
            }
        }

        return max == Long.MIN_VALUE ? 0 : max;
    }
}
//c++ solution

class Solution {
public:
    long long maximumSubarraySum(vector<int>& nums, int k) {

        long long maxv=LLONG_MIN;
        unordered_map<long long,int>hmap;
        vector<long long>presum;
        long long sum=0;
        presum.push_back(0);

        for(int i=0;i<nums.size();i++){
            sum+=nums[i];
            presum.push_back(sum);
            if(hmap.find(nums[i]-k)!=hmap.end())
                maxv=max(maxv,presum[i+1]-presum[hmap[nums[i]-k]]);
            
            if(hmap.find(nums[i]+k)!=hmap.end())
                maxv=max(maxv,presum[i+1]-presum[hmap[nums[i]+k]]);
            
            if(hmap.find(nums[i])!=hmap.end()){
                if(presum[i+1]<presum[hmap[nums[i]]+1])
                    hmap[nums[i]]=i;
            }
            else hmap[nums[i]]=i;
        }
        if(maxv==LLONG_MIN)return 0;
        return maxv;
    }
};