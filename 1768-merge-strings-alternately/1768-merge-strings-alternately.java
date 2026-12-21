class Solution {
    public String mergeAlternately(String word1, String word2) {
        String c="";
        char[] w1=word1.toCharArray();
        char[] w2=word2.toCharArray();
        int i=0;
        int j=0;
        int pick=0;
        while(i<=w1.length-1 && j<=w2.length-1){
            if(pick==0){
                c=c+w1[i];
                i=i+1;
                pick=1;
            }
            else{
                c=c+w2[j];
                j=j+1;
                pick=0;
            }
        }
            while(i<=w1.length-1){
                c=c+w1[i];
                i=i+1;
            }
            while(j<=w2.length-1){
                c=c+w2[j];
                j=j+1;
            }
        return c;
    }
}