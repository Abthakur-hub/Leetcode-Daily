class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=1; i<s.length(); i+=2){
            int a = (int)(s.charAt(i)-48);
            char b = s.charAt(i-1);
            char ch = (char)(b+a);
            sb.append(s.charAt(i-1));
            sb.append(ch);
        }
        if(s.length()!=sb.length())sb.append(s.charAt(s.length()-1));
        return sb.toString();
    }
}