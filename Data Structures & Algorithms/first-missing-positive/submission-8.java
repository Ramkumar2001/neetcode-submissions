class Solution {
    public int firstMissingPositive(int[] nums) {
        int len = nums.length;
        for(int i = 0; i < len; i += 1){
            if(nums[i] <= 0 || nums[i] > len) nums[i] = len + 1;
        }

        for(int i = 0; i < len; i += 1){
            int num = Math.abs(nums[i]);
            if(num > len) continue;

            int pos = num - 1;
            if(nums[pos] < 0) continue;

            nums[pos] = -1 * nums[pos];
        }

        for(int i = 1; i <= len; i += 1){
            if(nums[i-1] > 0) return i;
        }

        return len + 1;

    }
}