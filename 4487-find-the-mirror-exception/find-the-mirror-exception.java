class Solution {
    public int rev(int n){
        int r=0;
        while(n>0){
            r=r*10+(n%10);
            n/=10;
        }
        return r;
    }
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int i:set){
            int r=rev(i);
            if(!set.contains(r)){
                return i;
            }
        }
        return -1;
    }
}