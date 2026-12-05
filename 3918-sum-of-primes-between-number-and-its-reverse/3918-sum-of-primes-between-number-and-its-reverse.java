class Solution {
    public int sumOfPrimesInRange(int n) {
        int org = n;
        int rev =0;
        while (n != 0) {
            int digit = n % 10;
            rev = rev * 10 + digit;
            n /= 10;
        }
        int sum=0;
        if(rev >= org){
            for(int i=org;i<=rev;i++){
                if(isPrime(i)){
                    sum +=i;
                }
            }
        }
        else{
            if(rev == 1){
                rev =2;
            }
            for(int i=rev;i<=org;i++){
                if(isPrime(i)){
                    sum +=i;
                }
            }
        }
        return sum;
    }
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}