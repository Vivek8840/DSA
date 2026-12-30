class Solution {
    public String kthDistinct(String[] arr, int k) {
       Map<String,Integer> mp=new LinkedHashMap<>();
       for(String s:arr){
        mp.put(s,mp.getOrDefault(s,0)+1);
       }
       int crn=1;
       String ans="";
       for(String key:mp.keySet()){
        if(mp.get(key)==1){
        if(crn==k){
            ans=key;
            break;
        }
        else
        crn++;
        }

       }
       return ans;
    }
}