class Solution {
    public boolean checkDivisibility(int n) {
        int x=n;
        int sum=0;
        int product=1;
        while(n>0){
            int lastd=n%10;
            sum+=lastd;
            product*=lastd;
            n/=10;

        }
        int equals= sum+product;
        return x%equals==0;
    }
}