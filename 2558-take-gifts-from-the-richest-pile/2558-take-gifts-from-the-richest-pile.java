class Solution {
    public long pickGifts(int[] gifts, int k) {
        long ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
       for(int i:gifts){
        pq.add(i);
       } 
        for(int i=0;i<k;i++){
        int val = pq.poll();
        int temp = (int) Math.sqrt(val);
        pq.add(temp);

        }
        while(!pq.isEmpty()){
            ans += pq.poll();
        }
        return ans;
        
    }
}