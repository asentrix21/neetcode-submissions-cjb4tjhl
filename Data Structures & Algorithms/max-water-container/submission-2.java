class Solution {
    public int maxArea(int[] heights) {
        int i = 0; 
        int j = heights.length - 1;
        int maxArea = 0;
        while ( i < j){
            int width = j - i;
            int area = width * Math.min(heights[i], heights[j]);
            maxArea = Math.max(area, maxArea);
            if(heights[i] > heights[j]){
                j--;
            } else if(heights[j] > heights[i]){
                i++;
            } else if ( heights[i] == heights[j]){
                i++;
            }
        }
        return maxArea;
    }
}
// area = width * min(h1, h2), need 2 pointers method to compare the height of these two