class FreqStack {

    private final Map<Integer, Deque<Integer>> stackFreq;
    private final Map<Integer, Integer> elementFreq;
    public FreqStack() {
        stackFreq = new HashMap<>();
        elementFreq = new HashMap<>();
    }
    
    public void push(int val) {
        int newFreq = elementFreq.getOrDefault(val, 0) + 1;
        elementFreq.put(val, newFreq);
        stackFreq.computeIfAbsent(newFreq, k -> new ArrayDeque<>()).offerFirst(val);
    }
    
    public int pop() {
        //get the top element in most freq
        int maxCount = stackFreq.size();
        int element = stackFreq.get(maxCount).pollFirst();
        //update the element frequency map;
        int newFreq = elementFreq.get(element) - 1;
        elementFreq.put(element, newFreq);
        //delete if stack is empty
        if(stackFreq.get(maxCount).isEmpty()){
            stackFreq.remove(maxCount);
        }

        return element;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */