class Solution {
    public int maximumCostSubstring(String s, String chars, int[] vals) {
        int arr[] = new int[100001];
        for(int i=0; i<s.length(); i++){
            if(chars.contains(s.charAt(i)+""))  arr[i] = vals[chars.indexOf(s.charAt(i))];
            else arr[i] = s.charAt(i)-'a'+1;
        }
        int max = Integer.MIN_VALUE, sum = 0;
        for(int i = 0; i < s.length(); i++){
            sum += arr[i];
            max = Math.max(max, sum);
            if(sum < 0) sum = 0;
        }
        return max < 0 ? 0 : max;
    }
}

// c++ solution

class Solution {
public:
    int maximumCostSubstring(string s, string chars, vector<int>& vals) {
        unordered_map<char,int> mp;

        for(int i = 0;i<chars.size();i++)
            mp[chars[i]] = vals[i];

        vector<int> temp;

        for(char c : s){
            if(mp.find(c) != mp.end())
                temp.emplace_back(mp[c]); 
            else
                temp.push_back(c - 'a' + 1);
        }

        int ans = 0;
        int curr = 0;
        int n = temp.size();
        for(int i = 0;i<n;i++)
        {
            curr = max(temp[i],curr + temp[i]);
            ans = max(ans,curr);
        }

        return ans;
    }
};

//kandanes Algorithim

class Solution {
    public int maxSubArray(int[] nums) {
      long maxi=Long.MIN_VALUE;
        long sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum>maxi){
                maxi=sum;
            }
            if(sum<0){
                sum=0;
            }
        }
        return (int) maxi;
    }

    //if asked to return the subarray.

    // public int maxSubArray(int[] nums) {
    //   long maxi=Long.MIN_VALUE;
    //     long sum=0;
    //     int ansStart=-1;
    //     int ansEnd=-1;
    //     int start=0;
    //     for(int i=0;i<nums.length;i++){
    //         if(sum==0){start=i;}
    //         sum+=nums[i];
    //         if(sum>maxi){
    //             maxi=sum;
    //             ansStart=start;
    //             ansEnd=i;
    //         }
    //         if(sum<0){
    //             sum=0;
    //         }
    //     }
    //     return (int) maxi;
    // }

}