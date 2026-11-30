class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        //need to sort the position and speed arrays
        int[][] newArr = new int[position.length][2];
        for(int i = 0; i < position.length; i += 1){
            newArr[i][0] = position[i];
            newArr[i][1] = i;
        }

        Arrays.sort(newArr, (a, b) -> Integer.compare(a[0],b[0]));

        Deque<Double> stack = new ArrayDeque<>();

        for(int i = 0; i < newArr.length; i += 1){
            int pos = newArr[i][0];
            int s = speed[newArr[i][1]];
            double time = (target - pos)/(double)s;

            while(!stack.isEmpty() && time >= stack.peekFirst()){
                stack.pollFirst();
            }
            stack.offerFirst(time);
        }

        return stack.size();
    }
}
