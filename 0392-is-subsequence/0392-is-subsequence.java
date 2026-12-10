class Solution {
    public static boolean fxn(String s,String t,int i,int j){
        if(i==s.length()) return true;
        if(j==t.length()) return false;
        if(s.charAt(i)==t.charAt(j)){
            return fxn(s,t,i+1,j+1);
        }
        return fxn(s,t,i,j+1);
    }
    public boolean isSubsequence(String s, String t) {
        return fxn(s,t,0,0);
    }
}