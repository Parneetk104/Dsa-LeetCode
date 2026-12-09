class Solution {
    public String removeDuplicates(String s) {
        //A stack allows us to access the last remaining character immediately.
        Stack<Character> st = new Stack<>();
        for(char ch: s.toCharArray()){
            if(!st.isEmpty() && st.peek() == ch){
                st.pop();
            }else {
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();

    }
}