class Solution {
    public int fxn(int n){
        if(n==0) return 0;

        return (n&1) + fxn(n>>>1);
    }
    public int hammingWeight(int n) {
        return fxn(n);
    }
}