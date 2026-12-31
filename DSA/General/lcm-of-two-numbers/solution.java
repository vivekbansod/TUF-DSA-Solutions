class Solution {
    public int LCM(int a, int b) {

        int gcd = a;
        int temp = b;

        while (temp != 0) {
            int rem = gcd % temp;
            gcd = temp;
            temp = rem;
        }

        return (a / gcd) * b;
    }
}