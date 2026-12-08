class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Deque<Integer> stack = new ArrayDeque<>();
        int i=0 ;
        int j=0;
        while(j<popped.length){
            if (!stack.isEmpty() && popped[j] == stack.peek()) {
                stack.pop();
                j++;
            }
            else if (i < pushed.length){
                stack.push(pushed[i]);
                i++;
            }
            else{
                return false;
            }
        }
        return stack.isEmpty();
    }
}