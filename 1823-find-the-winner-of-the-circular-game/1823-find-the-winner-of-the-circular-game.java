class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new LinkedList<>();

        if(k==1) return n;

        for(int i=1; i<=n; i++){
            q.add(i);
        }
        int count = 1;

        while(q.size()!=1){
            if(count == k){
                q.remove();
                count = 1;
            }
            q.add(q.remove());
            count++;
        }
        return q.peek();
        
    }
}