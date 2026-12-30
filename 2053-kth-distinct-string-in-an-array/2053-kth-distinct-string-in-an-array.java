class Solution {
    public String kthDistinct(String[] arr, int k) {
        String[] letters = new String[arr.length];
        int idx = 0;

        for (int i = 0; i < arr.length; i++) {
            int matches = 0;

            for (int j = 0; j < arr.length; j++) {
                if (i == j) {
                    continue;
                }
                if (!arr[i].equals(arr[j])) {
                    matches++;
                }
            }

            if (matches == arr.length - 1) {
                letters[idx] = arr[i];
                idx++;
            }
        }

        if (idx < k) {
            return "";
        }

        return letters[k - 1];
    }
}
