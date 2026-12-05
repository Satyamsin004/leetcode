class Solution {
    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack();
        for(int i = 0 ; i < n;i++){
            char ch = s.charAt(i);
            if(st.isEmpty()){
                st.push(ch);
            }else if (Math.abs(ch - st.peek()) == 1 || Math.abs(ch - st.peek()) == 25){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder ans = new StringBuilder();
        for(int i = 0; i<st.size();i++){
            char c = st.get(i);
            ans.append(c);
        }
        return ans.toString();
        
    }
}