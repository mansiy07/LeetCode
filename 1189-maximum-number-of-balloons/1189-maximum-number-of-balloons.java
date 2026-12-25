class Solution {
    public int fxn(String text,int i,int freq[]){
        if(i==text.length()){
            return Math.min(freq[0],Math.min(freq[1],
                   Math.min(freq[2]/2,Math.min(freq[3]/2,freq[4]))));
        }
        char ch=text.charAt(i);
        if(ch=='b') freq[0]++;
        else if(ch=='a') freq[1]++;
        else if(ch=='l') freq[2]++;
        else if(ch=='o') freq[3]++;
        else if(ch=='n') freq[4]++;
        return fxn(text,i+1,freq);
    }
    public int maxNumberOfBalloons(String text) {
        int freq[]=new int[5];
        return fxn(text,0,freq);
    }
}