class Solution {
    public int primeUptoN(int n) {
int[] prime = new int[n+1];

//for mark al to the 1
for(int i =2; i<=n;i++){
prime[i]=1;
}


// for next elment 
// loop dosent need to loop till n because 
// eg we are saying n=7 
//start from k = j* j  but  n=30 so their is no need we ca simple run till sqrt N // n/
for(int j = 2; j<= n/j;j++){
//A small improvement: use j <= n / j instead of j <= Math.sqrt(n) to avoid floating-point calculations.



// for loop is running and j go the if j ==0 return to for looo
// and if j==1 cond will trur thats mean it is prime 
    if(prime[j]==1){
// after finding j is prime  we loop for go the factors  
// whenevwe we get the prime j so we dosent have to mrk 
// all his factors from strat eg 
// for 7 --> 7*2 7*3 7*4 7*5 7*6 7*7 TO THE N  
// BECuae the 7*2 is already marks zero  by->2 same for 7*3 marks zero by-> 3
// so we will start maring  from ----> j*j <--- this will reduce complexity
//
        for(int k = j*j;k<=n; k= k+j){

            prime[k]=0;

        }
    }
}
int count= 0;
for(int l = 2; l<=n;l++){

    if(prime[l]==1){
        count++;
        
    }
}

return count;



    }
}