class Solution {
    public int LCM(int a, int b) {

        int gcd =0;
        int orga =a;
        int orgb = b;


while(a!=0&&b!=0){

if(a>b){
    a=a%b;

}else{
    b= b%a;

}
}
if(a==0){
    gcd = b;
}else
gcd=a;

return (orga/gcd*orgb);

    }
}