class Solution {
    public int fxn(String s,int i,int count){
        if(i<0) return count;
        if(s.charAt(i)==' '){
            if(count>0) return count;
            return fxn(s,i-1,count);
        }
        return fxn(s,i-1,count+1);
    }
    public int lengthOfLastWord(String s) {
        return fxn(s,s.length()-1,0);
    }
}