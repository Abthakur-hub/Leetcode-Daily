class Solution {
    public boolean canAliceWin(int n) {
        if (n<10) return false;
        
        Boolean flag = true;
        int i=1;

        n-=10;

        while(true){
            if(n>=10-i){
                n-=10-i;
                i++;
            }
            else {
                if(i%2==0){
                    flag = false;
                    break;
                }
                else break;
            }
        }
        return flag;

    }
}