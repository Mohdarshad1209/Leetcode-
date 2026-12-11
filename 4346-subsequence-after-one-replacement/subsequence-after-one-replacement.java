class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        if(s.length()>t.length()){
            return false;
        }
        int i=0,j=0;
        int n=s.length();
        for(int k=0;k<t.length();k++){
            char c=t.charAt(k);
            if(s.charAt(i)==c){
                i++;
            }
            i=Math.max(i,j+1);
            if(s.charAt(j)==c){
                j++;
            }
            if(i==n||j==n){
                return true;
            }
        }
        return false;
    }
}