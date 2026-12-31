class Solution {
    public int findCenter(int[][] edges) {
    Map<Integer,Integer> mp=new HashMap<>();
    for(int [] num:edges){
        mp.put(num[0],mp.getOrDefault(num[0],0)+1);
        mp.put(num[1],mp.getOrDefault(num[1],0)+1);
    }
    int center=-1;
    int n=mp.size();
    for(int key:mp.keySet()){
        if(mp.get(key)==n-1)
        center=key;
    }
    return center;
    }
}