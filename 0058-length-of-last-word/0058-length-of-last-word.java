class Solution {
    public int lengthOfLastWord(String s) {
        String srr[]=s.split("\\s+");
        int n=srr.length;
        return srr[n-1].length();
    }
}