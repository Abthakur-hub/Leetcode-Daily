class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;

        TreeSet<Integer> set = new TreeSet<>();

        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
            for(int j=i; j<nums.length; j++){
                set.add(nums[j]);
                sum+= set.last() - set.first();
            }
            set.clear();
        }
        return sum;
    }
}