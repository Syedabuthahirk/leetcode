class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=0;
        int col=matrix[0].length-1;
        while(row<matrix.length && col>=0)
        {
            if(matrix[row][col]==target)   {
                System.out.print(matrix[row][col]+"a");
                return true;}
            else if(matrix[row][col]>target)  
            {
                System.out.print(matrix[row][col]+"b");
                col--;
        }
            else if(matrix[row][col]<target) {
                System.out.print(matrix[row][col]+"c");
                row++;
            }

        }
        return false;
    }
}