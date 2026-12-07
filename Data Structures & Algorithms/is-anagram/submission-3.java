class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        char[] str1 = s.toCharArray();
        char[] str2 = t.toCharArray();

        for(char str : str1){
            map1.put(str, map1.getOrDefault(str,0)+1);
        }
        for(char str : str2){
            map2.put(str, map2.getOrDefault(str,0)+1);
        }
        if(map1.equals(map2)) return true;
        return false;

    }
}
// approach - we need to hashmaps, in each of the maps we are storing character as the key and the character frequency as the value, and each of them storing values as we go like r:2 in the first string and the same way in the other string if 2 maps are equal we return true;