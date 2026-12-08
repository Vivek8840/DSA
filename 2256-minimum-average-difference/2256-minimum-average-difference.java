class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        // long pre[]=new long[n];
        // pre[0]=nums[0];
        // long suf[]=new long[n+1];
        // suf[n]=0;
        // for(int i=1;i<n;i++){
        //     pre[i]=nums[i]+pre[i-1];
        // }
        // for(int j=n-1;j>=0;j--){
        //     suf[j]=nums[j]+suf[j+1];
        // }\
        long total_sum=0;
        for(int i:nums){
            total_sum+=i;
        }
        int idx=n+1;
        long min=Long.MAX_VALUE;
        // for(int i=0;i<n;i++){
        //     long pre_av=pre[i]/(i+1);
        //    long suf_av=suf[i+1]/(Math.max(n-i-1,1));
        //     long absdiff=Math.abs(pre_av-suf_av);
        //     if(min>absdiff){
        //         min=absdiff;
        //         idx=i;
        //     }
        // }
        long pre=0;
        for(int i=0;i<n;i++){
          pre+=nums[i];
          long pre_av=pre/(i+1);
          long suf_av=(total_sum-pre)/(Math.max(n-i-1,1));
          long absdiff=Math.abs(pre_av-suf_av);
            if(min>absdiff){
                min=absdiff;
                idx=i;
            }
        }
        return idx;
    }
}