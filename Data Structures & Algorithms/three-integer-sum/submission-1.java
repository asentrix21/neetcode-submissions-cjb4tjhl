class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i<nums.length; i++){
            if(nums[i]>0) break;
            if(i>0 && nums[i] == nums[i-1]) continue; 
            int l = i + 1, r=nums.length-1;
            while( l < r){
                int sum = nums[i] + nums[l] + nums[r];
                if ( sum > 0 ){
                    r--;
                } else if ( sum < 0 ){
                    l++;
                } else {
                    res.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while(l<r && nums[l] == nums[l-1]){
                        l++;
                    }
                }
            }
        }
        return res;
        
    }
    // sort the array first. create a new signature like list in which we are going to add the elements. iterate the nums with i first and inside it check if nums[i]>0 then break and check if i>0 && nums[i] == nums[i-1] then continue the loop; then do the 2 sum algo with l and r and in the last else where we are adding the final elements in the res we need to iterate again to check for another pair and while(l<r  && nums[l] == nums[l-1]) l++;
}
