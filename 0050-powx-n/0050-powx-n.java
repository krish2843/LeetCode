class Solution {
    public double myPow(double x, int n) {
        long a = n;
        double ans = power(x, a < 0 ? -a : a);

        if (a < 0) {
            return 1.0 / ans;
        }

        return ans;
    }

    public double power(double x, long n) {
        if (n == 0) {
            return 1.0;
        }

        double half_pow = power(x, n / 2);
        double result = half_pow * half_pow;

        if (n % 2 != 0) {
            result *= x;
        }

        return result;
    }
}