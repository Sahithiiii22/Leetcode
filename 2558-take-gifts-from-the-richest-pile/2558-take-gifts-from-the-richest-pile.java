class Solution {
    public long pickGifts(int[] gifts, int k) {
        long ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<gifts.length;i++){
            pq.add(gifts[i]);
        }
        for(int i=0;i<k;i++){
        int val = pq.poll();
        int temp_ans = (int) Math.sqrt(val);
        int temp = (int)Math.floor(temp_ans);
        pq.add(temp);

        }
        while(!pq.isEmpty()){
            ans += pq.poll();
        }
        return ans;
        
    }
}