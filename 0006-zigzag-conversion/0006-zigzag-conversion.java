class Solution {
    public String convert(String s, int numRows) {
        int n=s.length();
        if(numRows==1 || numRows>n)
        return s;
        StringBuilder row[]=new StringBuilder[numRows];
       
        int i=0,j=0;
        boolean turn =true;
        for(int m=0;m<numRows;m++){
            row[m]=new StringBuilder();
        }
        while(j<n){
            char c=s.charAt(j);
            row[i].append(c);
               if(turn){
                if(i==numRows-1){
                turn=false;
                i--;}
                else
                i++;
               }
               else{
                if(i==0){
                    turn=true;
                    i++;
                }
                else
                i--;
               }

            j++;
        }
        StringBuilder sb=new StringBuilder();
        for(StringBuilder nm:row){
            sb.append(nm);
        }
        return sb.toString();

    }
}