class Solution {
    public int calPoints(String[] operations) {
        Stack <Integer> st = new Stack<>();
        int sum  = 0;
        for(int i=0;i<operations.length;i++){
            String s = operations[i];

            if(s.equals("+")){
                int top = st.pop();
                int top2 = st.peek();
                int temp_ans = top + top2;
                st.push(top);
                st.push(temp_ans);
            }
            else if(s.equals("D")){
                int top = st.peek();
                st.push(top*2);

            }
            else if(s.equals("C")){
                st.pop();
            }
            else{
                st.push(Integer.valueOf(s));
            }

        }
        for(int i : st){
            sum += i;
        }
        return sum;
        
    }
}