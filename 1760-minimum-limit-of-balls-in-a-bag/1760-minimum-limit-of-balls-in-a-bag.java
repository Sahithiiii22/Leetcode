class Solution {

    public Boolean isPossible(int[] nums, int maxOperations,int k){
    int n = nums.length;
        for(int i =0;i<n;i++){
            int val = nums[i];
            int temp = val/k;
            if(val%k!=0){
                temp++;
            }
            temp--;
            maxOperations-=temp;
            if(maxOperations<0){
                return false;
            }
        }
        return true;
    }
    
    public int minimumSize(int[] nums, int maxOperations) {
        int l =1;
        int r = (int)Math.pow(10,9);
        while(l<=r){
            int mid = l+(r-l)/2;
            if(isPossible(nums,maxOperations,mid)){
                r = mid -1;
            }
            else{
                l  = mid +1;
            }
        }
        
        return l;
    }
}