class Solution {
    public Boolean isPossible(int[] position,int m ,int k){
        Arrays.sort(position);
        int prev = position[0];
        m-=1;
        for(int i=0;i<position.length;i++){
            int val = position[i];
            if(val - prev>=k){
                m-=1;
                prev = val;
            }
            if(m<=0){
                return true;
            }
        }
        return false;

    }
    public int maxDistance(int[] position, int m) {
        int l = 1;
        int r = (int)Math.pow(10,9);
        while(l<=r){
            int mid = l+(r-l)/2;
            if(isPossible(position,m,mid)){
              l = mid +1;
            }
            else{
                r = mid -1;
            }
        }
        return r;
        
    }
}