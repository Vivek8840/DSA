class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m=s.length();
        int n=t.length();
        int h0=0;
        int h1=0;
        for(int i=0;i<n && h1<m;i++){
            char c=t.charAt(i);
            if(h1<m && s.charAt(h1)==c)
            h1++;
            if(h0+1>h1)
            h1=h0+1;

            if(h0<m && s.charAt(h0)==c)
            h0++;
        }
        return h1==m;
    }
}