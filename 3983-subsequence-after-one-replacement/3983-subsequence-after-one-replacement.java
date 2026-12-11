class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] a = new int[n];
        int[] b = new int[n];

        int j = 0;

        for(int i=0; i<n; i++){
            while(j<m && s.charAt(i)!=t.charAt(j)) j++;

            a[i] = j;
            if(j<m) j++;
        }

        j = m-1;

        for(int i=n-1; i>=0; i--){
            while(j>=0 && s.charAt(i)!=t.charAt(j)) j--;

            b[i] = j;
            if(j>=0) j--;
        }

        for(int i=0; i<n; i++){
            int l = (i==0) ? -1 : a[i-1];
            int r = (i==n-1) ? m : b[i+1];

            if(l+1 < r) return true;
        }

        return false;
    }
}