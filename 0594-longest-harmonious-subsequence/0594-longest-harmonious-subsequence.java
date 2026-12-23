class Solution {
    public int fxn(int nums[],int freq[],int i,int dp[]){
        if(i>=nums.length-1) return 0;
        if(dp[i]!=-1) return dp[i];
        int notTake=fxn(nums,freq,i+1,dp);
        int take=0;
        if(nums[i+1]-nums[i]==1){
            take=freq[i]+freq[i+1];
        }
        return dp[i]=Math.max(take,notTake);
    }
    public int findLHS(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int n=map.size();
        int arr[]=new int[n];
        int freq[]=new int[n];
        int k=0;
        for(int key:map.keySet()){
            arr[k]=key;
            k++;
        }
        Arrays.sort(arr);
        for(int i=0;i<n;i++){
            freq[i]=map.get(arr[i]);
        }
        if(n<2) return 0;
        int dp[]=new int[n];
        Arrays.fill(dp,-1);
        return fxn(arr,freq,0,dp);
    }
}