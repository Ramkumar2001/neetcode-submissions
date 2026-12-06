class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = piles[0];
        for(int p: piles){
            right = Math.max(right, p);
        }
        int ans = right;

        while(left <= right){
            int mid = left + (right - left)/2;
            int hrsToFinish = hoursToFinish(piles, mid);

            if(hrsToFinish <= h){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }

        return ans;
    }

    private int hoursToFinish(int[] piles, int k){
        double total = 0;
        for(int n : piles){
            total += Math.ceil((double)n/k);
        }

        return (int)total;
    }
}
