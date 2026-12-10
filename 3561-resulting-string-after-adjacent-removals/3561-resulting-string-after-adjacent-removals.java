class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char c:s.toCharArray()){
            int len = sb.length();
            if (len > 0 && isConsecutive(sb.charAt(len - 1), c)) {
                sb.deleteCharAt(len - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}