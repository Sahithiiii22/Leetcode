class Solution {
    public int singleNonDuplicate(int[] nums) {
         HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
    int temp = nums[i];
    map.put(temp, map.getOrDefault(temp, 0) + 1);
}

for(int num: nums){
    if(map.get(num) == 1){
        return num;
    }
}
return -1;
        
    }
}