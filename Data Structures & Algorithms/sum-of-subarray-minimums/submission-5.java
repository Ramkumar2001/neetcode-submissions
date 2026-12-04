class Solution {
    public int sumSubarrayMins(int[] arr) {
       int[] nextSmallestToRight = new int[arr.length];
       Arrays.fill(nextSmallestToRight, -1);
       Deque<Integer> stack = new ArrayDeque<>();
       int MOD = 1_000_000_007;

       long ans = 0;
       for(int i = 0; i < arr.length; i += 1){
        while(!stack.isEmpty() && arr[i] <= arr[stack.peekFirst()]){
            nextSmallestToRight[stack.pollFirst()] = i;
        }
        stack.offerFirst(i);
       }

       stack.clear();

       int[] nextSmallestToLeft = new int[arr.length];
       Arrays.fill(nextSmallestToLeft, -1);

       for(int i = arr.length - 1; i >= 0; i -= 1){
        while(!stack.isEmpty() && arr[i] < arr[stack.peekFirst()]){
            nextSmallestToLeft[stack.pollFirst()] = i;
        }
        stack.offerFirst(i);
       }

       for(int i = 0; i < arr.length; i += 1){
        int left = nextSmallestToLeft[i];
        int right = nextSmallestToRight[i] == -1? arr.length : nextSmallestToRight[i];

        ans += arr[i] * (i - left) * (right - i);
        ans = ans % MOD;
       }

       return (int) ans;

    }
}
