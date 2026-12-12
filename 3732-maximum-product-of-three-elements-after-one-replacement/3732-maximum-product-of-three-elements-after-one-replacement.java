
import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

       long  n = nums.length;
        long a = nums[0];
        long b = nums[1];

        for(int i=1; i<n; i++){
            long c = (long)Math.abs(nums[i]);
            if(c>=Math.abs(a)){
                b=a;
                a=c;
            }
            else if(c>=Math.abs(b)) b=c;
        }
        if(a*b<0)return a*b*(-100000L);
        return a*b*100000L;
    }
}
