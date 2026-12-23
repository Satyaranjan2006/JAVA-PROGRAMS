class Solution {
    public int minOperations(int[] nums, int x) {
        int n=nums.length;
        //HashMap<Integer>mp=new HashMap<>();
        long sum=0;
        for(int num:nums){
            sum+=num;
        }
        long target=sum-x;
        if(target<0){
            return -1;
        }
        if(target==0){
            return n;
        }
        int low=0;
        int windowsum=0;
        int len=-1;
        for(int high=0;high<n;high++){
            windowsum+=nums[high];
            while(low<=high && windowsum>target){
                windowsum-=nums[low];
                low++;
            }
            if(windowsum==target){
                len=Math.max(len,high-low+1);
            }
        }
        if(len==-1){
            return -1;
        }
        return n-len;
    }
}
// c++ solution

class Solution {
public:
    static int minOperations(vector<int>& nums, int x) {
        int n=nums.size();
        int prefix=nums[0];
        int sz=n;
        for(int i=1; i<n; i++){
            if (prefix>x) {
                sz=i;
                break;
            }
            prefix+=nums[i];
        }
        
        if (sz==n && prefix<x) 
            return -1;

        prefix-=nums[sz-1];
        int idx=sz-1;
        int ans=INT_MAX;
        if (idx>=0 && prefix==x) ans=sz-1;

        int suffix=0;
        for (int j=n-1; j>=0; j--) {
            suffix+=nums[j];
            while (suffix+prefix>x && prefix>0){
                idx--;
                prefix-=nums[idx];
                if (suffix+prefix <=x ) break;
            }
            if (suffix+prefix==x){
                ans=min(ans, (n-j)+idx);
            } 
            if (suffix>=x) break;
        }
        return ans==INT_MAX?-1 : ans;
    }
};

auto init = []() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    cout.tie(nullptr);
    return 'c';
}();