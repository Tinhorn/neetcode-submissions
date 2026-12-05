class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> other = new HashSet<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (!other.isEmpty()) {
                if (other.contains(num)) {
                    return true;
                }
            }
            other.add(num);
        }

        return false;
    }
}