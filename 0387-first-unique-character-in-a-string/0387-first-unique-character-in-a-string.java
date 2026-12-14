class Solution {
    public static int fxn(String s,int i){
        if(i==s.length()) return -1;
        char ch=s.charAt(i);
        if(s.indexOf(ch)==s.lastIndexOf(ch)) return i;
        return fxn(s,i+1);
    }
    public int firstUniqChar(String s) {
        return fxn(s,0);
    }
}