class Solution {
    public String longestCommonPrefix(String[] strs) {
         StringBuilder sb=new StringBuilder();
         int n=strs.length;
         int len=Integer.MAX_VALUE;
         for(String w:strs){
            len=Math.min(w.length(),len);
         }
         for(int i=0;i<len;i++){
            char c =strs[0].charAt(i);
            for(int j=1;j<n;j++){
                if(c!=strs[j].charAt(i))
                return sb.toString();
            }
            sb.append(c);

         }
         return sb.toString();
    }
}