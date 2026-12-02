class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int val = arr[i];
            map.put(val,map.getOrDefault(val,0)+1);

        }
        HashSet<Integer> set = new HashSet<>();
        for(int num:map.values()){
            if(!set.add(num)){
                return false;
            }
        }
        return true;

        }
    }
