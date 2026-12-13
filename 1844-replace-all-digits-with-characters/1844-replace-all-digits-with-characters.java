class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=1; i<s.length(); i+=2){
            char ch = (char)(s.charAt(i-1) + (int)(s.charAt(i)-48));
            sb.append(s.charAt(i-1));
            sb.append(ch);
        }
        if(s.length()!=sb.length())sb.append(s.charAt(s.length()-1));
        return sb.toString();
    }
}