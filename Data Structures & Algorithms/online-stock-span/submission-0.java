class StockSpanner {
    
    private final Deque<int[]> stack;

    public StockSpanner() {
        stack = new ArrayDeque<>();
    }
    
    public int next(int price) {
        int count = 1;
        while(!stack.isEmpty() && price >= stack.peekFirst()[0]){
            count += stack.pollFirst()[1];
        }
        stack.offerFirst(new int[]{price, count});
        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */