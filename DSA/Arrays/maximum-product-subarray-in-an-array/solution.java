class Solution {
    public int maxProduct(int[] nums) {

        int maxEnding = nums[0];
        int minEnding = nums[0];
        int maxProduct = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int tempMax = Math.max(nums[i],
                    Math.max(maxEnding * nums[i], minEnding * nums[i]));

            minEnding = Math.min(nums[i],
                    Math.min(maxEnding * nums[i], minEnding * nums[i]));

            maxEnding = tempMax;

            maxProduct = Math.max(maxProduct, maxEnding);
        }

        return maxProduct;
    }
}