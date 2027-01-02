class Solution {
    public int secondHighest(String s) {
        int n1=-1;
        int temp=0;
        int n2=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                temp = s.charAt(i) - '0';
                if(temp>n1){
                    n2=n1;
                    n1 = temp;
                }
                else if(temp<n1 && temp >n2){
                    n2 = temp;
                }
                else{
                    continue;
                }
            }
        }
        if(n1 == n2){
            return -1;
        }
        return n2;
    }
}