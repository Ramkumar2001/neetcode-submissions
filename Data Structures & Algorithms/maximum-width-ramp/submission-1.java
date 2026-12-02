class Solution {
    public int maxWidthRamp(int[] nums) {
        int[] maxToRight = new int[nums.length];
        int max = nums[nums.length - 1];

        for(int i = nums.length - 1; i >= 0; i -= 1){
            max = Math.max(max, nums[i]);
            maxToRight[i] = max;
        }

        int l = 0, r = 0;
        max = 0;

        while(l<=r && r < nums.length){
            if(nums[l] > maxToRight[r]){
                l += 1;
                continue;
            }
            else{
                max = Math.max(max, r - l);
                r += 1;
            }
        }

        return max;
        
    }
}
