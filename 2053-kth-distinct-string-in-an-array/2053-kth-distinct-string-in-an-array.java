class Solution {
    public String fxn(String arr[],HashMap<String,Integer> map,int i,int k){
        if(i==arr.length) return "";
        if(map.get(arr[i])==1){
            k--;
            if(k==0) return arr[i];
        }
        return fxn(arr,map,i+1,k);
    }
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        return fxn(arr,map,0,k);
    }
}