class Solution {
    public String encode(List<String> strs){
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
        // 7#Sushant5#Behal
    }

    public List<String> decode(String strs){
        List<String> res = new ArrayList<>();
        int i = 0; 
        while(i < strs.length()){
            int j = i;
            while(strs.charAt(j) != '#'){
                j++;
            }
            int len = Integer.parseInt(strs.substring(i,j));
            i = j + 1; 
            j = i + len;
            res.add(strs.substring(i,j));
            i = j;
        }
        return res;
    }

}