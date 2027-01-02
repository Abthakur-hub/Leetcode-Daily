class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                int a = s.charAt(i)-'0';

                if(a>first){
                    second = first;
                    first = a;
                }
                else if(a>second && a<first){
                    second = a;
                }
            }
        }
        return second;
    }
}