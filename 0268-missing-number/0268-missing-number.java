class Solution {
    public int fxn(int nums[],int i){
        if(i==nums.length) return 0;
        return nums[i]+fxn(nums,i+1);
    }
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int total=n*(n+1)/2;
        int sum=fxn(nums,0);
        return total-sum;
    }
}