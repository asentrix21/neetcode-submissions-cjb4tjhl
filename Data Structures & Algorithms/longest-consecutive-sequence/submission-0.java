class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for ( int i: nums){
            set.add(i);
        }
        int longest = 0;
        for(int j : set){
            if(!set.contains(j-1)){
                int length = 1;
                while(set.contains(j+length)){
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
        
    }
}
