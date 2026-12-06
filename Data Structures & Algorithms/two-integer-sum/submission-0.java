class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer,Integer> sum = new HashMap<>(nums.length);

        for(int i = 0; i < nums.length; i++){
            int restSum = target - nums[i];
            if(sum.containsKey(restSum)){
            return new int[]{ sum.get(restSum), i};
           }
         sum.put(nums[i], i);

        }

        return new int[]{0,0};

    }
}
