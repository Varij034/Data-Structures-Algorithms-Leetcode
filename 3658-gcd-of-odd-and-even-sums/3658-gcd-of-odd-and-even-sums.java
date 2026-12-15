class Solution {
    public int gcdOfOddEvenSums(int n) {
        int even =sumOfFirstNEven(n);
        int odd =sumOfFirstNOdd(n);
        return GCD(even,odd);
    }
    public int GCD(int a, int b){
        int gcd = 1;
        int max = Math.max(a, b);
        for(int i= max; i>= 1;i--){
            if(a % i ==0 && b %i==0){
                gcd =i;
                break;
            }
        }
        return gcd;
    }
    public int sumOfFirstNEven(int n) {
        return n * (n + 1);
    }
    public int sumOfFirstNOdd(int n) {
        return n * n;
    }
}