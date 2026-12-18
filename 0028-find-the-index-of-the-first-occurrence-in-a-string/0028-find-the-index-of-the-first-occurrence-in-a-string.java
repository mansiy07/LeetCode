class Solution {
    public static int fxn(String haystack,String needle,int i,int j){
        if(i==needle.length()) return j-needle.length();
        if(j==haystack.length()) return -1;
        char ch=needle.charAt(i);
        char ch2=haystack.charAt(j);
        if(ch==ch2){
            return fxn(haystack,needle,i+1,j+1);
        }
        return fxn(haystack,needle,0,j-i+1);
    }
    public int strStr(String haystack, String needle) {
        return fxn(haystack,needle,0,0);
    }
}