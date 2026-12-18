class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];
        int[] leftProduct = new int[nums.length];
        int[] rightProduct = new int[nums.length];

        leftProduct[0] = 1;
        leftProduct[1] = nums[0];
        for (int i = 2; i < nums.length; i++) {
            leftProduct[i] = nums[i - 1] * leftProduct[i - 1];
        }
        rightProduct[nums.length - 1] = 1;
        rightProduct[nums.length - 2] = nums[nums.length - 1];
        for (int j = nums.length - 2; j >= 0; j--) {
            rightProduct[j] = nums[j + 1] * rightProduct[j + 1];
        }

        result[0] = rightProduct[0];
        result[nums.length - 1] = leftProduct[nums.length - 1];
        for (int i = 0; i < nums.length; i++) {
            result[i] = leftProduct[i] * rightProduct[i];
        }
        return result;
    }
}
