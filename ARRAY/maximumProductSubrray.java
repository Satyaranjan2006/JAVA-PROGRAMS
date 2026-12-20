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