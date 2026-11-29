class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < temperatures.length; i += 1){
            while(!stack.isEmpty() && temperatures[i] > temperatures[stack.peekFirst()]){
                int idx = stack.pollFirst();
                ans[idx] = i - idx;
            }
            stack.offerFirst(i);
        }

        return ans;
    }
}
