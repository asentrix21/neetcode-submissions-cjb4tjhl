class Solution {
    public boolean isPalindrome(String s) {
        String cleanedStr = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int l = 0; 
        int r = cleanedStr.length()-1;
        while(l<r) {
            if(cleanedStr.charAt(l) != cleanedStr.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
