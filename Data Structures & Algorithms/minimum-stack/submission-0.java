class MinStack {

    private final Deque<int[]> stack;
    //value, min

    public MinStack() {
        stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        if(stack.isEmpty()){
            stack.offerFirst(new int[]{val, val});
            return;
        }

        int[] topElement = stack.peekFirst();
        stack.offerFirst(new int[]{val, Math.min(val, topElement[1])});
        return;
    }
    
    public void pop() {
        stack.pollFirst();
    }
    
    public int top() {
        return stack.peekFirst()[0];
    }
    
    public int getMin() {
        return stack.peekFirst()[1];
    }
}
