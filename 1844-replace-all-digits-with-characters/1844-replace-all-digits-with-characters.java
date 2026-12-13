class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        char []  arr=s.toCharArray();
        for(int i=0;i<n-1;i+=2){
            char c=arr[i];
            char d=(char)(c+(arr[i+1]-'0'));
            arr[i+1]=d;
        }
        return String.valueOf(arr);
    }
}