class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set=new HashSet<>(); 
        // key =n
        // value =count of n 
        // this is set only rt 
        for(int n:nums){
            if(set.contains(n)){
                return true; 
            }else{
                set.add(n);
            }
        }
        return false; 
        
    }
}