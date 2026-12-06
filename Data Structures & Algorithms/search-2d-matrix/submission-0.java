class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int left = 0, right = matrix[0].length * matrix.length - 1;
        int nr = matrix.length, nc = matrix[0].length;
        while(left <= right){
            int mid = left + (right - left)/2;

            int r = mid/nc;
            int c = mid%nc;
            if(matrix[r][c] == target) return true;
            else if(target > matrix[r][c]) left = mid + 1;
            else right = mid - 1;
        }

        return false;
    }
}
