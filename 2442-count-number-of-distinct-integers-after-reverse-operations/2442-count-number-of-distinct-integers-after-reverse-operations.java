class Solution {
    public int countDistinctIntegers(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            int rev=0;
            if(!set.contains(num)){
                set.add(num);
            }
            while(num!=0){
                int digit = num%10;
                rev = rev *10 + digit;
                num /= 10;
            }
            if(!set.contains(rev)){
                set.add(rev);
            }
        }
        int res = set.size();
        return res;
    }
}