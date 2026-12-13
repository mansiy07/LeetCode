// class Solution {
//     public static int fxn(String word1,String word2,int i,int j,int dp[][]){
//         if(i==word1.length() || j==word2.length()){
//             return 0;
//         }
//         if(dp[i][j]!=-1) return dp[i][j];
//         if(word1.charAt(i)==word2.charAt(j)){
//             return dp[i][j]=1+fxn(word1,word2,i+1,j+1,dp);
//         }
//         int notTake1=fxn(word1,word2,i+1,j,dp);
//         int notTake2=fxn(word1,word2,i,j+1,dp);
//         return dp[i][j]=Math.max(notTake1,notTake2);
//     }
//     public int minDistance(String word1, String word2) {
//         int n=word1.length();
//         int m=word2.length();
//         int dp[][]=new int[n+1][m+1];
//         for(int i=0;i<n;i++){
//             Arrays.fill(dp[i],-1);
//         }
//         int ansLCS=fxn(word1,word2,0,0,dp);
//         return n+m-2*ansLCS;  //here the ask for min so that we subtract the 2 from length(where the element not match)
//     }
// }


// Tabulation

class Solution{
    public int minDistance(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        int dp[][]=new int[n+1][m+1];
        for(int i=n-1;i>=0;i--){
            for(int j=m-1;j>=0;j--){
                if(word1.charAt(i)==word2.charAt(j)){
                    dp[i][j]=1+dp[i+1][j+1];
                }else{
                    int notTake1=dp[i+1][j];
                    int notTake2=dp[i][j+1];
                    dp[i][j]=Math.max(notTake1,notTake2);
                }
            }
        }
        int ansLCS=dp[0][0];
        return n+m-2*ansLCS;
    }
}