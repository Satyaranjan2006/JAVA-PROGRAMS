import java.util.Arrays;
import java.util.Collections;
class Solution {
    public int maxProduct(int[] nums) {
        int prefix=1;
        int n=nums.length;
        int suffix=1;
        int maxi=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(prefix==0){prefix=1;}
            if(suffix==0){suffix=1;}

            prefix=prefix*nums[i];
            suffix=suffix*nums[n-i-1];
            //counting the max
            int ans=Math.max(prefix,suffix);
            maxi=Math.max(maxi,ans);

            
        }
    //     int n=nums.length;
    // int  mul=1;
    //   //first sort the array in decreasing order
    //   //start the loop  0 to n-1
    //   //create a mul variable and keep in the multiple result tiil the end of the length
    //   Arrays.sort(nums);
    //   for(int i=n-1;i>0;i--){
    //   mul=mul*nums[i];
      
      return maxi;
    }
}

// c++
class Solution {
public:
    int maxProduct(vector<int>& nums) {
        bool foundVal=false;
        int sol=INT_MIN,posProduct=1,negProduct=1,maxVal=INT_MIN;
        for(int i=0;i<nums.size();i++){
            if(nums[i]>0){
                posProduct*=nums[i];
                if(negProduct!=1)
                negProduct*=nums[i];
            }
            else if(nums[i]<0){
                if(negProduct==1){
                    negProduct=posProduct*nums[i];
                    posProduct=1;
                }
                else{
                    foundVal=true;
                    int oldPos=posProduct;
                    posProduct=negProduct*nums[i];
                    negProduct=oldPos*nums[i];
                }
            }
            else{
                posProduct=1;
                negProduct=1;
            }
            maxVal=max(maxVal,nums[i]);
            sol=max(sol,posProduct);
        }
        if(foundVal==false && maxVal<=0)
        return maxVal;
        return sol;
    }
};