class Solution {
    public char shift(char c, int x){
        return (char) (c + x);
    }
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
       
        for(int i = 0; i < s.length(); i++){
             char ch = s.charAt(i);
            if(i % 2 != 0){
                char sh = shift(s.charAt(i - 1), ch - '0');
                sb.append(sh);
            }else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}