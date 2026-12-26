class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n =bulbs.size();
        int nums[]=new int[101];
        for(int i : bulbs){
            nums[i]++;
        }
       List<Integer> ans=new ArrayList<>();
       for(int i=0;i<=100;i++){
        if(nums[i]%2!=0){
            ans.add(i);
        }
       }
       return ans;
    }
}