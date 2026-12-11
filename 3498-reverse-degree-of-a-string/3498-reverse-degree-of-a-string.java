class Solution {
    public int reverseDegree(String s) {
        int total=0;
        for (int i = 0; i < s.length(); i++) {
            int reversePos = 26 - (s.charAt(i) - 'a');
            total += reversePos * (i + 1);
        }
        return total;
    }
}