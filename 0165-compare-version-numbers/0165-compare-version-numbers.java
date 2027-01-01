class Solution {
    public int compareVersion(String version1, String version2) {
        int n=version1.length();
        int m=version2.length();
        
        int i=0;int j=0;
        while(i<n || j<m){
          long val1=0;
        long val2=0; 
        while(i<n && version1.charAt(i)!='.'){
            val1=val1*10+(version1.charAt(i)-'0');
            i++;
        }
        while(j<m && version2.charAt(j)!='.'){
            val2=val2*10+(version2.charAt(j)-'0');
            j++;
        }
        if(val1>val2)
        return 1;
        if(val1<val2)
        return -1;

        i++;
        j++;
        }
        return 0;

    }
}