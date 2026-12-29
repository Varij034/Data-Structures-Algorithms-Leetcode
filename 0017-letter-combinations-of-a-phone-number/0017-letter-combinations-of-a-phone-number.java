class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }
        String[] keypad = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
        };
        result.add("");
        for (char digit : digits.toCharArray()) {
            List<String> temp = new ArrayList<>();
            String letters = keypad[digit - '0'];
            for (String combination : result) {
                for (char letter : letters.toCharArray()) {
                    temp.add(combination + letter);
                }
            }
        result = temp;
        }
        return result;
    }
}