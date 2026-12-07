class Solution {
    public String reverseByType(String s) {
        StringBuilder sb = new StringBuilder(s);
        int i=0;
        int j= sb.length() -1;
        while(i<j){
            if (Character.isLetter(sb.charAt(i)) && Character.isLetter(sb.charAt(j))){
                char ch = sb.charAt(i);
                sb.setCharAt(i, sb.charAt(j));
                sb.setCharAt(j, ch);
                i++;
                j--;
            }
            else if(!Character.isLetter(sb.charAt(i))){
                i++;
            }
            else if(!Character.isLetter(sb.charAt(j))){
                j--;
            }
        }
        i=0;
        j= sb.length() -1;
        while(i<j){
            if (!Character.isLetter(sb.charAt(i)) && !Character.isLetter(sb.charAt(j))){
                char ch = sb.charAt(i);
                sb.setCharAt(i, sb.charAt(j));
                sb.setCharAt(j, ch);
                i++;
                j--;
            }
            else if(Character.isLetter(sb.charAt(j))){
                j--;
            }
            else if(Character.isLetter(sb.charAt(i))){
                i++;
            }
        }
        return sb.toString();
    }
}