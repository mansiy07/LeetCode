class Solution {
    public static int fxn(int[] digits,int i,int j,int k,boolean[] visited) {
        int n=digits.length;
        if(i==n) return 0;
        if(j==n) return fxn(digits,i+1,0,0,visited); //j=start from i+1
        if(k==n) return fxn(digits,i,j+1,0,visited); //k=start from j+1
        int count=0;
        if(i!=j && j!=k && i!=k && digits[i]!=0 && digits[k]%2==0) {
            int num=digits[i]*100+digits[j]*10+digits[k];
            if(!visited[num]) {
                visited[num]=true;
                count=1;
            }
        }
        return count+fxn(digits,i,j,k+1,visited);
    }
    public int totalNumbers(int[] digits) {
        return fxn(digits,0,0,0,new boolean[1000]);
    }
}