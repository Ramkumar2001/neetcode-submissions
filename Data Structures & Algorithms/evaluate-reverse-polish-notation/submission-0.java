class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(String token: tokens){
            if(token.equals("+")){
                stack.offerFirst(stack.pollFirst() + stack.pollFirst());
            }
            else if(token.equals("-")){
                int a = stack.pollFirst();
                int b = stack.pollFirst();
                stack.offerFirst(b - a);
            }
            else if(token.equals("*")){
                stack.offerFirst(stack.pollFirst() * stack.pollFirst());
            }
            else if(token.equals("/")){
                int a = stack.pollFirst();
                int b = stack.pollFirst();
                stack.offerFirst(b/a);
            }
            else{
                stack.offerFirst(Integer.parseInt(token));
            }
        }

        return stack.pollFirst();
    }
}
