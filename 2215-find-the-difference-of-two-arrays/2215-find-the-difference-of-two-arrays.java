class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> row1 = new ArrayList<>(nums1.length);
            for (int num1 : nums1) {
                if (!row1.contains(num1)) {
                    row1.add(num1);
                }
            }
        List<Integer> row2 = new ArrayList<>(nums2.length);
            for (int num2 : nums2) {
                if (!row2.contains(num2)) {
                    row2.add(num2);
                }
            }
        for(int i=0;i<row1.size();i++){
            for(int j=0;j<row2.size();j++){
                if (row1.get(i).equals(row2.get(j))){
                    row1.remove(i);
                    row2.remove(j);
                    i--;
                    break;
                }
            }
        }
        result.add(row1);
        result.add(row2);
        return result;
    }
}