// class Solution {
//     public int[] fxn(int nums[],int target,int i,int j){
//         if(i==nums.length){
//             return new int[]{-1,-1};
//         }
//         if(j==nums.length){
//             return fxn(nums,target,i+1,i+2);
//         }
//         if(nums[i]+nums[j]==target){
//             return new int[]{i,j};
//         }
//         return fxn(nums,target,i,j+1);
//     }
//     public int[] twoSum(int[] nums,int target){
//         return fxn(nums,target,0,1);
//     }
// }  
// //Recursive solution is not working due to stackoverflow nd the time complexity goes very high


// Iterative 

class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0; i<nums.length; i++ ){
           for(int j= i+1; j<nums.length; j++){
            if(nums[i]+nums[j] == target){
                return new int[] {i,j};
                }
            }
        }
        return null;
    }
}