class Solution {
    public static int fxn(int arr[],int i,int sum){
        if(i==arr.length) return sum;
        for(int j=i;j<arr.length;j++){
            if((j-i+1)%2!=0){
                for(int k=i;k<=j;k++){
                    sum+=arr[k];
                }
            }
        }
        return fxn(arr,i+1,sum);
    }
    public int sumOddLengthSubarrays(int[] arr) {
        return fxn(arr,0,0);
    }
}