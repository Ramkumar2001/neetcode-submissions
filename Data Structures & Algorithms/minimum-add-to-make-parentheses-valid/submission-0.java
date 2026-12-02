class Solution {
    public int minAddToMakeValid(String s) {
        int open = 0;
        int close = 0;
        Deque<Character> stack = new ArrayDeque<>();

        for(char c: s.toCharArray()){
            if(c == ')') close += 1; else open += 1;
            if(!stack.isEmpty() && c == ')' && stack.peekFirst() == '('){
                stack.pollFirst();
            }
            else{
                stack.offerFirst(c);
            }
        }
        
        if(stack.size() == 0){ //every open had a close
            return close - open;
        }
        
        return stack.size();
    }
}
