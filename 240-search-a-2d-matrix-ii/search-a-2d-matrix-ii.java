class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int total_rows=matrix.length;
        int total_column=matrix[0].length;
        int row=0;
        int col=total_column-1;

        while(row<total_rows && col>=0){
            if (matrix[row][col]==target){
                return true;

            }
            else if(matrix[row][col]<target){
                row++;
            }
            else{
                col--;
            }
        }
        return false;
    }
}