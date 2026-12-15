class Solution {
    public double myPow(double x, int n) {
        long binFom = n;
        if(binFom < 0){
            //x = 1/x;
            binFom = -binFom;
        }
        double ans = 1;
        while(binFom > 0){
            if(binFom % 2 == 1){
                ans *= x;
            }
            x *= x;
            binFom /= 2;
        }
        return n < 0 ? 1.0 / ans : ans;
    }
}