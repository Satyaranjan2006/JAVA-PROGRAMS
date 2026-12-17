class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

//  int n=nums.length;
//         //create a hashset that will store the arraylists,// then .
//         HashSet<List<Integer>>uniqueTriplets=new HashSet<>();
//         //ArrayList<List<Integer>>triplets=new ArrayList<>();

//         for(int i=0;i<n;i++){
//             for(int j=i+1;j<n;j++){
//                 for(int k=j+1;k<n;k++){
//                     if(nums[i]+nums[j]+nums[k]==0){
//                         ArrayList<Integer> list=new ArrayList<>(
//                             //here we store list value of 3 elements
//                             Arrays.asList(nums[i],nums[j],nums[k])
//                         );
//                            Collections.sort(list);
//                            uniqueTriplets.add(list);
//                           //triplets.add(list);
//                     }
                   
//                 }
//             }
//         }
//         return new ArrayList<>(uniqueTriplets);
//         //return triplets;

      int n=nums.length;
      Arrays.sort(nums);
      List<List<Integer>> ans=new ArrayList<>();
      for(int i=0;i<n;i++){
        if(i>0 &&nums[i]==nums[i-1]) continue;
        
            int j=i+1;
            int k=n-1;

        
        while(j<k){
            int sum=nums[i]+nums[j]+nums[k];
            if(sum==0){
                ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
                j++;
                k--;
                while(j<k && nums[k]==nums[k+1]) k--;
                while(j<k && nums[j]==nums[j-1]) j--;
            }else if(sum<0){
                j++;
            }else{
                k--;
            }
        }

      }
      return ans;
    }
}