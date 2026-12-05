class Solution {
    public int mySqrt(int x) {
        if(x == 0 || x == 1) return x;
        int left = 0, right = x/2;
        int ans = 0;
        while(left <= right){
            int mid = left + (right-left)/2;
            if((long)mid * mid == (long)x) return mid;
            else if((long)mid * mid > (long)x) right = mid - 1;
            else{
                ans = Math.max(ans, mid);
                left = mid + 1;
            }
        }

        return ans;
    }
}