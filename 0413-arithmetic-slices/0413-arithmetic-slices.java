class Solution {
    public static int fxn(int nums[],int i,int dp[]){
        if(i<2) return 0;
        if(dp[i]!=-1) return dp[i];
        if(nums[i]-nums[i-1]==nums[i-1]-nums[i-2]){
            return dp[i]=1+fxn(nums,i-1,dp);
        }
        return dp[i]=0;
    }
    public int numberOfArithmeticSlices(int[] nums) {
        int dp[]=new int[nums.length];
        Arrays.fill(dp,-1);
        int ans=0;
        for(int i=2;i<nums.length;i++){
            ans+=fxn(nums,i,dp);
        }
        return ans;
    }
}