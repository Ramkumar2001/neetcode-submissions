class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<int[]> stack = new ArrayDeque<>();
        //[index, height]
        int ans = 0;
        for(int i = 0; i < heights.length; i += 1){
            int newIdx = i;
            while(!stack.isEmpty() && heights[i] <= stack.peekFirst()[1]){
                int[] top = stack.pollFirst();
                newIdx = top[0];
                ans = Math.max(ans, top[1]*(i - top[0]));
            }
            stack.offerFirst(new int[]{newIdx, heights[i]});
        }

        while(!stack.isEmpty()){
            int[] top = stack.pollFirst();
            ans = Math.max(ans, top[1]*(heights.length - top[0]));
        }

        return ans;
    }
}
