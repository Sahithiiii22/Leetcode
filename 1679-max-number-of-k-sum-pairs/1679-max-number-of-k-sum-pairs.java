class Solution {
    public int maxOperations(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int num : nums) {

            int complement = k - num;

            if (num == complement) {

                if (map.getOrDefault(num, 0) >= 2) {
                    count++;
                    map.put(num, map.get(num) - 2);
                }

            } else if (map.getOrDefault(num, 0) > 0 &&
                       map.getOrDefault(complement, 0) > 0) {

                count++;
                map.put(num, map.get(num) - 1);
                map.put(complement, map.get(complement) - 1);
            }
        }

        return count;
    }
}