class Solution {
    public int majorityElement(int[] nums) {
        

        int mcandidate=0;
        int count =0;


        for(int num : nums){


                if(count ==0){
//only assigning bala why are you increasing count 
//count increase when we find its occurance 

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