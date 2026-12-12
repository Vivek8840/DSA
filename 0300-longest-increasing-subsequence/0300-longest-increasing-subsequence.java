class Solution {
    public int lengthOfLIS(int[] nums) {
     int ans=1;
     int prev=nums[0];
    
     int n=nums.length;
    int dp[]=new int[n];
    Arrays.fill(dp,1);
     for(int i=1;i<n;i++){
       
        for(int j=0;j<i;j++){
           if(nums[j]<nums[i]){
            dp[i]=Math.max(dp[i],dp[j]+1);
           }
        }
        ans=Math.max(ans,dp[i]);
     }
     return ans;

    }
//     private int solve(int idx,int prev,int ans,int nums[]){
//        if(idx>nums.length)
//        return 0;
//         if(idx==nums.length)
//         return ans;
//         int run=idx;
//         while(idx<nums.length-1 && prev>nums[idx]){
//           idx++;
//         }
//         int take=solve(idx+1,prev=nums[idx],ans+1,nums);
//         int nottake=solve(run+1,prev,ans,nums);
//         ans=Math.max(take,nottake);
//         return ans;


//     }
}