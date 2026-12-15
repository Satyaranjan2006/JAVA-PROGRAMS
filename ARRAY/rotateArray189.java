class Solution {
    public void rotate(int[] nums, int k) {
       int n=nums.length;

       int key=k;
       if(k>n){
        key=k%n;
       }
       int temp[]=new int[n];
       //first keep the data like [5,6,7,_,_,_,_]
       for(int i=0;i<key;i++){
        temp[i]=nums[n-key+i];
       }
       //then loop to keep the data like [5,6,7,1,2,3,4]

       for(int i=0;i<n-key;i++){
        temp[key+i]=nums[i];
       }
       for(int i=0;i<n;i++){
        nums[i]=temp[i];
       }
    }
}
