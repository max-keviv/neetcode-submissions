class NumMatrix {
    public static int sum[][];
    public NumMatrix(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        sum = new int[n][m];
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                sum[i][j] = ((j-1 < 0) ? 0 : sum[i][j-1]) + ((i-1 < 0) ? 0 : sum[i-1][j]) - ((i - 1 < 0 || j - 1 < 0) ? 0 : sum[i-1][j-1]) + matrix[i][j];
                // System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int upper = (row1 - 1 < 0 || col1 - 1 < 0) ? 0 : sum[row1-1][col1-1];
        int upperleft = (col1 - 1 < 0) ? 0 : sum[row2][col1-1];
        int upperright = (row1 - 1 < 0) ? 0 : sum[row1-1][col2];
        int bottom = sum[row2][col2];
        // System.out.println("upper " + upper + " upperleft " + upperleft + " upperright " + upperright + " bottom " + bottom);
        return bottom - upperright - upperleft + upper;
    }
}
//  38 - 14 - 24 + 8
/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */