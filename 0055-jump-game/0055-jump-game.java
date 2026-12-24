class Solution {
    public int fxn(int nums[],int i,int dp[]){
        if(i>=nums.length-1) return 1;
        if(dp[i]!=-1) return dp[i];
        for(int j=1;j<=nums[i];j++){
            if(fxn(nums,i+j,dp)==1){
                return dp[i]=1;
            }
        }
        return dp[i]=0;
    }
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        return fxn(nums,0,dp)==1;
    }
}