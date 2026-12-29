class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        List<int[]> res = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entrySet : map.entrySet()){
            res.add(new int[]{entrySet.getKey(), entrySet.getValue()});
        }
        res.sort((a,b) -> b[1] - a[1]);

        int[] res1 = new int[k];
        for(int i = 0; i<k; i++){
            res1[i] = res.get(i)[0];
        }
        return res1;
    }
}
