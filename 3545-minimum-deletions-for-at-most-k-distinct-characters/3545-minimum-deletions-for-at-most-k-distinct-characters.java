class Solution {
    public int minDeletion(String s, int k) {
        Integer[] freq = new Integer[26];
        Arrays.fill(freq,0);

        for(int i=0; i<s.length(); i++){
            freq[s.charAt(i)-'a']++;
        }
        Arrays.sort(freq, Collections.reverseOrder());
        int i=0;
        while(freq[i]!=0){
            i++;
        }
        int sum = 0;
        while(i>=k){
            sum+=freq[i];
            i--;
        }
        return sum;
    }
}