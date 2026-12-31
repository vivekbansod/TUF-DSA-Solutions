import java.util.*;
class Solution {
    public boolean isArmstrong(int n) {
        

        int count = 0;
        int org = n;
        int arm =0;
        if(n<0){
            return false;
        }

        if(n ==0){
            return true;
        }

        while(org!=0){

            count++;

           org = org/10;

        }
         org = n;


        while(org!=0){

            int lastd= org%10;
            org= org/10;

             arm = arm+(int)Math.pow(lastd,count);

    }
return arm == n;

    }
}