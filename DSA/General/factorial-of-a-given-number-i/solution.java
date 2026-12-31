class Solution {
    public int factorial(int n) {

int factorial = 1;
if(n==0){
    return 1;
}

for(int i =0; i<=n-1;i++){

    factorial = factorial*(n-i);
}

return factorial;

    }
}