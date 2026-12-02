class Solution {
    public int reductionOperations(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int cnt=0,op=0;
        for(int i=1;i<n;i++){
            if(nums[i]!=nums[i-1]){
                cnt++;
            }
            op+=cnt;
        }
        return op;
    }
}