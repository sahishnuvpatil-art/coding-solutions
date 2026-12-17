class Solution {

    static int countWays(int n) {
        return solve(0,n);
    }
    static int solve(int curr , int n){
        if(curr==n)return 1;
        if(curr>n)return 0;
        int c1=solve(curr+1,n);
        int c2=solve(curr+2,n);
        int c3=solve(curr+3,n);
        
        return c1+c2+c3;
        
    }
}
