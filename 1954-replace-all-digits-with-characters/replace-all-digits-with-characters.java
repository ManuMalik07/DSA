class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder("");
        
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch>='a' && ch<='z'){
                sb.append(ch);
            }
            else{
                int x = (int)ch + (s.charAt(i-1)-'0');
                sb.append((char)x);
            }
        }
        return sb.toString();
    }
}