class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String a : words){
            boolean flag = false;
            int j = 0;
            while(i<s.length() && j<a.length() && s.charAt(i)==a.charAt(j)){
                i++;
                j++;
                flag = true;
            }
            if(i==s.length() && j==a.length()) return true;
            else if(flag == false || i==0 || j!=a.length() ) return false;;
        }
        return (i==s.length()? true : false);
    }
}