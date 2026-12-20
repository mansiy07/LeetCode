class Solution {
    public long count(long n,long place) {
        long higher=n/(place*10);
        long current=(n/place)%10;
        long lower=n%place;        
        if(current==0) return higher*place;
        if(current==1) return higher*place+lower+1;
        return (higher+1)*place;
    }
    public int fxn(long n,long place) {
        if(place>n) return 0;
        return (int)(count(n,place)+fxn(n,place*10));
    }
    public int countDigitOne(int n) {
        return fxn(n,1);
    }
}
