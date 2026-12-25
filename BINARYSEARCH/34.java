class Solution {
    public int[] searchRange(int[] nums, int target) {
       int ans[]={-1,-1}; //it will keep the data of first and last indexes.
       int start=searchIndeces(nums,target,true);
       int end=searchIndeces(nums,target,false);
       ans[0]=start;
       ans[1]=end;

       return ans;
    }

    public int  searchIndeces( int[] nums,int target,boolean firstOccurance){
        int n=nums.length;
        int low=0;
        int  high=n-1;
        int result=-1;

        while(low<=high){
            //if any data not matched like ,the perticular number is not found,so -1,-1 will be returned as it will be called twice.
            int mid=low+(high-low)/2;

            if(nums[mid]>target){
                high=mid-1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                result=mid;
                //if firstOccurance becames true so the search will be continue toleft to get the first occurance.else the search will  continue to right of mid to get the last occurance.
                if(firstOccurance){
                    //hence search will be continue to left.
                    high=mid-1;
                }else{
                    //it will search the towards right
                    low=mid+1;
                }
            }

        }
        return result;
    }
}
