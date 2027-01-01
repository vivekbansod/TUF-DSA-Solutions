class Solution {
    public int majorityElement(int[] nums) {
        

        int mcandidate=0;
        int count =0;


        for(int num : nums){


                if(count ==0){

                    mcandidate = num;
                    // count++;

                }if(num ==mcandidate){

                    count++;

                }else{
                    count--;
                }



        }
        return mcandidate;
    }
}