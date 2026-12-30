class Solution {
    public int minLights(int[] lights) {
      int n=lights.length;
     int lited[]=new int [n+1];
     for(int i =0;i<n;i++){
        int val=lights[i];
        if(val>0){
            int left=Math.max(0,i-val);
            int right=Math.min(n-1,val+i);
            // System.out.println("Left "+left+" Right "+right);
            lited[left]++;
            lited[right+1]--;

        }
     }
    //  for(int i=0;i<=n;i++){
    //     System.out.print(lited[i]+" ");
    //  }
    //  System.out.println();
     int lighted=-1;
     int count=0;
     int active=0;
     for(int i=0;i<n;i++){
        active+=lited[i];
        if(active==0 && i>lighted){
            // System.out.println("in at :"+i);
            count++;
            lighted=i+2;
        }
     }
     
     return count;
    }
}