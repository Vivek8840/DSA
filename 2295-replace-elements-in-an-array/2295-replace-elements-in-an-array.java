class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        int m=operations.length;
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<n;i++){
            mp.put(nums[i],i);
        }
        for(int j=0;j<m;j++){
            int val=operations[j][0];
            int newval=operations[j][1];
            int idx=mp.get(val);
            mp.remove(val);
            mp.put(newval,idx);
            nums[idx]=newval;
        }
        return nums;
    }
}