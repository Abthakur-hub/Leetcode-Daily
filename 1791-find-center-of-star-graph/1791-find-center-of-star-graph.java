class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i<edges.length; i++){
            for(int j=0; j<edges[0].length; j++){
                if(!list.contains(edges[i][j]))list.add(edges[i][j]);
                else return edges[i][j];
            }
        }
        return -1;
    }
}