class Solution {
    public int[] findPeakGrid(int[][] mat) {
        int row = mat.length;
        int col = mat[0].length;

        int start = 0;
        int end = col - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            int maxRow = findMaxRow(mat, mid);

            int value = mat[maxRow][mid];

            int left = mid > 0
                ? mat[maxRow][mid - 1] : -1;

            int right = mid < col - 1
                ? mat[maxRow][mid + 1] : -1;

            if (value > left && value > right) {
                return new int[]{maxRow, mid};
            } 
            else if (left > value) {
                end = mid - 1;
            } 
            else {
                start = mid + 1;
            }
        }

        return new int[]{-1, -1};
    }

    public int findMaxRow(int[][] mat, int col) {
        int maxRow = 0;

        for (int i = 1; i < mat.length; i++) {
            if (mat[i][col] > mat[maxRow][col]) {
                maxRow = i;
            }
        }

        return maxRow;
    }
}