class Solution {
    public String reverseStr(String s, int k) {
        char arr[]=s.toCharArray();
        int n=arr.length;
        // a b c d e f g    k=2
        // a b c d    e f g 
        // b a c d     f e g 
        if(n<k){
            swap(0,n-1,arr);
           

        }
        else{
            int j=0;
        while(j+(2*k)<n){
            swap(j,j+k-1,arr);
        j+=(2*k);
        }
        if(j<n){

            swap(j,Math.min(n-1,j+k-1),arr);
        }
        }
         return String.valueOf(arr);
    }
    private void swap(int i, int j, char[] arr){
         while(i<j){
                char temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
    }
}