class Solution {
    public int[] numberGame(int[] nums) {
       int n = nums.length;
      
    //     PriorityQueue <Integer> pq = new PriorityQueue<>();
    //     for(int i=0;i<nums.length;i++){
    //         pq.add(nums[i]);
    //     }
    //     int[] arr = new int[n];
    //    int j =0;
    //    while(pq.size()>0){
    //     int alice = pq.poll();
    //     int bob = pq.poll();
    //     arr[j] = bob;
    //     j++;
    //     arr[j] = alice;
    //     j++;
    //    }
    //    return arr;

    Arrays.sort(nums); //O(nlogn)
    for(int i=0;i<n;i+=2){
        int temp = nums[i];
        nums[i] = nums[i+1];
        nums[i+1] = temp;
    }
    return nums;

        
        
    }
}