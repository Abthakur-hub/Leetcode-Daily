class Solution {
    public boolean checkString(String s) {
        
        boolean flag = false;
        int i=0;

        while(i<s.length()){
            if(s.charAt(i)=='b') flag = true;
            else {
                if(flag){
                    return false;
                }
            }
            i++;
        }
        return true;
    }
}