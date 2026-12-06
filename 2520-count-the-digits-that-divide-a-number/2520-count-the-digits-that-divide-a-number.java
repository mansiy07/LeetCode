class Solution {
    public int countDigits(int num) {
        return fxn(num,num);
    }
    public int fxn(int n,int num) {
        if(n==0) return 0;
        int val=n%10; 
        if(val!=0 && num%val==0){
            return 1+fxn(n/10,num);
        }
        return fxn(n/10,num);
    }
}