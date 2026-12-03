class Solution {
    public String removeTrailingZeros(String num) {
        StringBuilder sb = new StringBuilder();
        int i=0;
        int j=num.length()-1;
        while(i<=j){
            if(num.charAt(j) == '0'){
                j--;
            }
            else{
                sb.append(num.charAt(i));
                i++;
            }
        }
        return sb.toString();
    }
}