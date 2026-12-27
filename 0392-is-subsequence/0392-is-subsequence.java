class Solution {
    public boolean isSubsequence(String s, String t) {
        int n=s.length();
        int o=t.length();
        int i=0;
        if(n==0)
        return true;
        for(int j=0;j<o;j++){
            char c=t.charAt(j);
            if(i<n && s.charAt(i)==c){
                i++;
            }
            if(i==n)
            break;
        }
        return i==n;
    }
}