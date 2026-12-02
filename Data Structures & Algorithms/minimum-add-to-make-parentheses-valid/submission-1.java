class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for(char c: s.toCharArray()){
            if(!stack.isEmpty() && c == ')' && stack.peekFirst() == '('){
                stack.pollFirst();
            }
            else{
                stack.offerFirst(c);
            }
        }
    
        return stack.size();
    }
}
