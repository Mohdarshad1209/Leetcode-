class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int l=sb.length();
            if(l>0){
                int d=Math.abs(sb.charAt(l-1)-ch);
                if(d==1 || d==25){
                    sb.setLength(l-1);
                    continue;
                }
            }
            sb.append(ch);
        }
        return sb.toString();
    }
}