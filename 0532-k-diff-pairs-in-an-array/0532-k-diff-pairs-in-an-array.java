class Solution {
    public int findPairs(int[] nums,int k) {
        if(k<0) return 0;
        Arrays.sort(nums);
        int i=0,j=1,count=0;
        while(j<nums.length){
            if(i==j || nums[j]-nums[i]<k){
                j++;
            }else if(nums[j]-nums[i]>k){
                i++;
            }else{
                count++;
                int a=nums[i],b=nums[j];
                while(i<nums.length && nums[i]==a) i++;
                while(j<nums.length && nums[j]==b) j++;
            }
        }
        return count;
    }
}