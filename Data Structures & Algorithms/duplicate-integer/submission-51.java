class Solution {
    public boolean hasDuplicate(int[] nums) {
        // this is nested loop that has 0(1) time and 0^2 time 
        for(int i=0; i<nums.length; i++){
            // bound the j 
            for(int j=i+1; j<nums.length; j++){
                if(nums[i]==nums[j]){
                    return true; 
                }
            }
        }
        return false; 
        
    }
}