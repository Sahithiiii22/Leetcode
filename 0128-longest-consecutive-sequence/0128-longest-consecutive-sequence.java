class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        HashSet <Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int max_len = 0;
        for(int num:set){
            if (!set.contains(num - 1)) {
            int count = 1;
            int current = num;
            while(set.contains(current+1)){
                count++;
                current++;
            }
            max_len = Math.max(max_len,count);
             }
        }
        return max_len;

    }
}