class Solution {
    public boolean hasDuplicate(int[] nums) {
        //first we need to have an int value for what we are comparing in the list. additionally need to create a hash map

        
        Map<Integer, Integer> seen = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int need = nums[i];    
            if(seen.containsKey(nums[i])) {
                return true;
            }
            seen.put(need, i);
        }
        return false;
    }
}