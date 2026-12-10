class Solution {
    int len[],count[];
    public int fxn(int nums[],int i){
        if(len[i]!=0) return len[i];
        len[i]=1;
        count[i]=1;
        for(int j=0;j<i;j++){
            if(nums[i]>nums[j]){
                int x=1+fxn(nums,j);
                if(x>len[i]){
                    len[i]=x;
                    count[i]=count[j];
                }
                else if(x==len[i]){
                    count[i]+=count[j];
                }
            }
        }
        return len[i];
    }
    public int findNumberOfLIS(int[] nums) {
        int n=nums.length;
        len=new int[n];
        count=new int[n];
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max,fxn(nums,i));
        }
        int ans=0;
        for(int i=0;i<n;i++){
            if(len[i]==max){
                ans+=count[i];
            }
        }
        return ans;
    }
}