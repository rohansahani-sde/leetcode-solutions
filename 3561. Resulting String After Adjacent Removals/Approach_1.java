class Solution {
    public String resultingString(String s) {
        Stack<Character> st =new Stack<>();
        for(char ch: s.toCharArray()){
            if(st.isEmpty()){
                st.push(ch);
            }
            else{
                int diff = Math.abs(ch - st.peek());
                if(diff ==1 || diff ==25) st.pop();
                else st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty())sb.append(st.pop());
        return  sb.reverse().toString();
    }
}