class MyQueue {

    private final Deque<Integer> s1;
    private final Deque<Integer> s2;
    //can only use offerFirst, pollFirst, peekFirst and size
    public MyQueue() {
        s1 = new ArrayDeque<>();
        s2 = new ArrayDeque<>();
    }
    
    public void push(int x) {
        s1.offerFirst(x);
    }
    
    public int pop() {
        if(s2.size() != 0) return s2.pollFirst();

        while(!s1.isEmpty()){
            s2.offerFirst(s1.pollFirst());
        }

        return s2.pollFirst();
    }
    
    public int peek() {
        if(s2.size() != 0) return s2.peekFirst();

        while(!s1.isEmpty()){
            s2.offerFirst(s1.pollFirst());
        }

        return s2.peekFirst();
    }
    
    public boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */