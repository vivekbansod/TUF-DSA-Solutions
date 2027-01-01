class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int MAXsum = nums[0];


        for(int i = 1; i<nums.length; i++){


                currentSum = Math.max(nums[i], currentSum + nums[i]);

                MAXsum = Math.max(currentSum , MAXsum);

        }
            return MAXsum;



    }
}