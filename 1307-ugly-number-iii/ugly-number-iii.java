class Solution {
    private long gcd(long a,long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    private long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab=lcm(a,b);
        long ac=lcm(a,c);
        long bc=lcm(b,c);
        long abc=lcm(a,bc);

        long left=1;
        long right=Long.MAX_VALUE;
        while(right>left){
            long mid=left+(right-left)/2;
            long cnt=(mid/a)+(mid/b)+(mid/c)-((mid/ab)+(mid/ac)+(mid/bc))+(mid/abc);
            if(cnt>=n){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        return (int)left;
    }
}