class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>();

        for(int n: asteroids){
            boolean include = true;
            while(!stack.isEmpty() && n < 0 && stack.peekFirst() > 0){
                int diff = n + stack.peekFirst();
                if(diff < 0){
                    stack.pollFirst();
                }
                else if(diff == 0){
                    include = false;
                    stack.pollFirst();
                    break;
                }
                else{
                    include = false;
                    break;
                }
            }

            if(include){
                stack.offerFirst(n);
            }
        }

        int[] ans = new int[stack.size()];
        for(int i = ans.length - 1; i >= 0; i -= 1){
            ans[i] = stack.pollFirst();
        }

        return ans;
    }
}