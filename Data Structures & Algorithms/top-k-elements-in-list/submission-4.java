class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i : nums){
            map.put(i, map.getOrDefault(i, 0)+1); // {1:2. 2;3, 3:1}
        }
        List<int[]> list = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            list.add(new int[] {entry.getKey(), entry.getValue()});
        } // [1,2][2,3][3,1]
        list.sort((a,b) -> b[1] - a[1]); // [3,1][2,3][1,2]

        int[] res = new int[k];
        for(int i = 0; i<k; i++){
            res[i] = list.get(i)[0];
        }
        return res;
    }
}