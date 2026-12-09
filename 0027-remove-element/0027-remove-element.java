class Solution {
    public static int fxn(int[] nums,int val,int i,int j) {
        if(i==nums.length) return j;
        if(nums[i]!=val) {
            nums[j]=nums[i];
            return fxn(nums,val,i+1,j+1);
        }
        return fxn(nums,val,i+1,j);
    }
    public int removeElement(int[] nums,int val) {
        return fxn(nums,val,0,0);
    }
}
