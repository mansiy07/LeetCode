class Solution {
    public static char fxn(String s,String t,int i,char ans){
        if(i==t.length()) return ans;
        if(i<s.length()) ans^=s.charAt(i);
        ans^=t.charAt(i);  //here ^ will remove the matching string (s.charAt(i)==t.charAt(j))
        return fxn(s,t,i+1,ans);
    }
    public char findTheDifference(String s, String t) {
        return fxn(s,t,0,'\0');
    }
}
