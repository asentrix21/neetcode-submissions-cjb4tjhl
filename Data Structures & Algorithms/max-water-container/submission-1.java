class Solution {
    public int maxArea(int[] heights) {
        int i = 0; 
        int j = heights.length - 1; 
        int maxArea = 0; 
        while (i<j){
            int width = j - i;
            int minHeight = Math.min(heights[i], heights[j]);
            int area = width * minHeight; 
            if(heights[i] > heights[j]){
                j--;
            } else if(heights[j] > heights[i]){
                i++;
            } else {
                i++;
            }
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
        
    }
}
