class Solution {
    public long subArrayRanges(int[] nums) {
        long ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++){

           long min= Long.MAX_VALUE;
      long max=Long.MIN_VALUE;
        for(int j=i;j<n;j++){
            min=Math.min(min,nums[j]);
            max=Math.max(max,nums[j]);
            ans+=(long)max-min;
        }
        }
        return ans;
    }
}