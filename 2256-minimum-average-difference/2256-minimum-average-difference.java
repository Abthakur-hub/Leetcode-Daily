class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        
        if(n==1) return 0;
        long[] prefix = new long[n];

        prefix[0]=nums[0];

        for(int i=1; i<n; i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        long[] suffix = new long[n];

        suffix[n-1]=nums[n-1];

        for(int i=n-2; i>=0; i--){
            suffix[i] = suffix[i+1]+nums[i];
        }

        int a = 0;
        long min = Long.MAX_VALUE;

        for(int i=0; i<n-1; i++){
            Long b = Math.min(min , Math.abs((prefix[i]/(i+1))-(suffix[i+1]/(n-i-1))));
            if(min>b){
                min=b;
                a=i;
            }
        }
        if(min > prefix[n-1]/(n)) return n-1;
        return a;
    }
}