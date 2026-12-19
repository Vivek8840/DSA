class Solution {
    public String reverseWords(String s) {
        String srr[]=s.split("\\s+");
        int n=srr.length;
        int i=0,j=n-1;
        while(i<j){
            String temp=srr[i];
            srr[i]=srr[j];
            srr[j]=temp;
            i++;
            j--;
        }
        StringBuilder sb=new StringBuilder();
        for(String x:srr){
            sb.append(x).append(" ");
        }
        return sb.toString().trim();
    }
}