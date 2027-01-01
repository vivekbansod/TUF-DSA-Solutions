class Solution {
    public int GCD(int a, int b) {

// while(a!=0&&b!=0){

// if(a>b){

//     a= a%b;
// }else
// b= b%a;


// }
// if(a==0){
//     return b;
// }else
// return a;
while(b!=0){

int temp = b;
b = a%b;

a= temp;


}
return a ;


    }
}