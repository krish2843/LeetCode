class Solution {
    public double myPow(double x, int n) {
        long a =n;
        double op= power(x,a<0?-a:a);
        if(a<0){
            return 1.0/op;
        }
        return op;
    }
    public double power(double x, long n ){
        if(n==0){return 1.00;}
        double half_power=power(x,n/2);
        double half_powersq=half_power*half_power;
        if(n%2!=0){
            half_powersq=x*half_powersq;
        }
        
    return half_powersq;
    }
}