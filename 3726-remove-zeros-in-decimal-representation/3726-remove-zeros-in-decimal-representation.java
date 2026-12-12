class Solution {
    public long removeZeros(long n) {
        String str = String.valueOf(n);
        int[] digits = new int[str.length()];
        for (int i = 0; i < str.length(); i++) {
            digits[i] = str.charAt(i) - '0';
        }
        int count = 0;
        for (int num : digits) {
            if (num != 0) {
                count++;
            }
        }
        int[] result = new int[count];
        int index = 0;
        for (int num : digits) {
            if (num != 0) {
                result[index++] = num;
            }
        }
        long res = 0L;
        for (int digit : result) {
            res = res * 10 + digit;
        }
        return res;
    }
}
