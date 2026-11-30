class Solution {
        public Boolean isPossible(int[] candies, long k , int limit){
            int n = candies.length;
            for(int i=0;i<n;i++){
                int val = candies[i];
                int temp = val/limit;
                k-=temp;

                if(k<=0){
                    return true;
                
                }
                
            }
            return false;
        }

    public int maximumCandies(int[] candies, long k) {
        int l = 1;    
        int r = (int)Math.pow(10,7);
        while(l<=r){
            int mid = l+(r-l)/2;
            if(isPossible(candies,k,mid)){
                l = mid +1;
            }
            else{
               r = mid -1;
            }
        }
        return r;
    }
}