class Solution {
    public int[] twoSum(int[] nums, int target) {
        //goal is to find 2 integers that equal the target
        //as we walk through the array, store each number in a hash map

        Map<Integer, Integer> seen = new HashMap<>();   // fix 1
        //now we iterate through
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (seen.containsKey(need)) {               // fix 2
                return new int[]{ seen.get(need), i };  // fix 3: semicolon
            }                                           // fix 4: close the if HERE
            seen.put(nums[i], i);   //no match, so remember this number for later
        }
        return new int[0];
    }
}