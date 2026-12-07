class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        String s = hamsters;

        if(n==1){
            if(s.charAt(0)=='H')return -1;
            else return 0;
        }
        if(n==2){
            if(s.charAt(0)=='.'&& s.charAt(1)=='.') return 0;
            else if( s.charAt(0)=='.'|| s.charAt(1)=='.') return 1;
            else return -1;
        }
        
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<n; i++){
            if(s.charAt(i)=='H'){
                if(i<n-1 && s.charAt(i+1)=='.' && !set.contains(i-1)) set.add(i+1);
                else if(i>0 && s.charAt(i-1)=='.')set.add(i-1);
                else return -1;
            }
        }
        return set.size();
    }
}