class Solution {
    public int bulbSwitch(int n) {
        // if(n==0) return 0;
        // if(n<=3) return 1;
        // int count = 0;
        // for(int i=1; i<=n; i++){
        //     if(issquare(i)) count++;
        // }
        return (int)(Math.sqrt(n));
    }
    // boolean issquare(int a){
    //     int b = (int)(Math.sqrt(a));
    //     return (b*b==a?true:false);
    // }
    // return (int)Math.sqrt(n);
}