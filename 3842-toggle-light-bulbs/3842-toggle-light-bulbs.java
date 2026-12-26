class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();

        for(int n : bulbs){
            if(!list.contains(n))list.add(n);
            else list.remove(Integer.valueOf(n));
        }
        Collections.sort(list);
        return list;
    }
}