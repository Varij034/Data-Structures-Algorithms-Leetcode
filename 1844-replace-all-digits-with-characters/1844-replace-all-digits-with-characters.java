class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int i=0;
        while(i<s.length()){
            if (Character.isLetter(s.charAt(i))) {
                sb.append(s.charAt(i));
                i++;
            }
            else{
                char shifted = (char) (s.charAt(i - 1) + (s.charAt(i) - '0'));
                sb.append(shifted);
                i++;
            }
        }
        return sb.toString();
    }
}