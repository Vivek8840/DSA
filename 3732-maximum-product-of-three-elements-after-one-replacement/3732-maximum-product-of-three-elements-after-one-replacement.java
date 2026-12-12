class Solution {
    public long maxProduct(int[] nums) {
        int max1=0;
        int max2=0;
        for(int i:nums){
            if(max1<Math.abs(i)){
                max2=max1;
                max1=Math.abs(i);
            }
            else if (max2<Math.abs(i)){
                max2=Math.abs(i);
            }
        }
        long prod=(long)max1*max2*100000;
        return prod;
    }
}