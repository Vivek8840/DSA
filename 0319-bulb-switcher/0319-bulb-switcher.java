class Solution {
    public int bulbSwitch(int n) {

        
        if(n<=1)
        return n;
        int i=1;
        while(i*i<=n){
            i++;
        }
        return i-1;
        // boolean [] blub=new boolean[n+1];
        // Arrays.fill(blub,true);
        // for(int i=2;i<=n;i++){
        //         if(i==2){
        //             int j=i;
        //             while(j<=n){
        //                 blub[j]=false;
        //                 j+=2;
        //             }

        //         }
        //         else{
        //             int j=i;
        //             while(j<=n){
        //                 blub[j]=(blub[j])?false:true;
        //                 j+=i;
        //             }
        //         }
        // }
        // int count=0;
        // for(int i=1;i<=n;i++){
        //     if(blub[i])
        //     count++;
        // }
        // return count;

    }
}