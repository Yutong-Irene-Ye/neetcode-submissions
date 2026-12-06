class Solution {
    public boolean hasDuplicate(int[] nums) {
        // before you sort is this an array?
        Arrays.sort(nums); 
        for(int i=1; i<nums.length; i++){
            if(nums[i]==nums[i-1]){
                return true; 
            }
        }
        return false; 
        
    }
}