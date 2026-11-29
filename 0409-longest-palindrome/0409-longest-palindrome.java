class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        int count =0;
        Boolean oddFound = false;
        for(int freq: map.values()){
            count+=(freq/2)*2;

            if(freq %2!=0){
                oddFound = true;
            }

        }
        if(oddFound){
            count++;
        }
        return count;
        
    }
}