class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = weights[0];
        int right = 0;
        int ans = left;
        for(int w: weights){
            left = Math.max(left, w);
            right += w;
        }

        while(left <= right){
            int mid = left + (right-left)/2;
            int daysReq = daysRequired(weights, mid);

            if(daysReq <= days){
                ans = mid;
                right = mid - 1;
            }
            else{
                left = mid + 1;
            }
        }

        return ans;

    }

    private int daysRequired(int[] weights, int capacity){
        int days = 1, total = 0;
        int i = 0;
        while(i < weights.length){
            if(total + weights[i] > capacity){
                days += 1;
                total = 0;
            }

            total += weights[i];
            i += 1;
        }

        return days;
    }
}