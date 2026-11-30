class Solution{
    public long minimumMoney(int[][] transactions){
        long loss=0,maxCash=0;
        for(int[] t:transactions){
            loss+=Math.max(0,t[0]-t[1]);
            maxCash=Math.max(maxCash,Math.min(t[0],t[1]));
        }
        return loss+maxCash;
    }
}
