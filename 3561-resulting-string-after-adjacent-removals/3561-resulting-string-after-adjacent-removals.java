class Solution {
    public String resultingString(String s) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < s.length(); i++){
            int a = (int)(s.charAt(i));
            if(!st.isEmpty() && (s.charAt(i)=='a' && st.peek()==122 || s.charAt(i)=='z' && st.peek()==97)){
                st.pop();
                continue;
            }
            if(!st.isEmpty() && (a==st.peek()+1 || a==st.peek()-1)){
                st.pop();
            }
            else st.push(a);
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            char b = (char)(int)(st.pop());
            sb.append(b);
        }
        sb = sb.reverse();
        return sb.toString();
    }
}