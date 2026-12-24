class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] prefMax = new int[n];
        int[] suffMax = new int[n];

        prefMax[0] = height[0];
        suffMax[n-1] = height[n-1];

        for(int i = 1; i<n; i++){
            prefMax[i] = Math.max(height[i], prefMax[i-1]);
        }

        for(int i = n - 2; i>=0; i--){
            suffMax[i] = Math.max(height[i], suffMax[i+1]);
        }

        int totalHeight = 0; 
        for(int i = 0; i<n; i++){
            int water = Math.min(prefMax[i], suffMax[i]) - height[i];
            totalHeight += water;
        } 
        return totalHeight;
        
    }
}
// int[] prefMax = its going to be a list where we are going to start with int i = 1 because the prefix would be 0 and then we are calculate prefMax.add(math.max(i, i-1))   