class Solution {
    public static int fxn(int nums[],int i,int majorEle,int count){
        if(i==nums.length) return majorEle;
        if(count==0) majorEle=nums[i];
        if(nums[i]==majorEle) count++;
        else count--;
        return fxn(nums,i+1,majorEle,count);
    }
    public int majorityElement(int[] nums) {
        return fxn(nums,0,0,0);
    }
}