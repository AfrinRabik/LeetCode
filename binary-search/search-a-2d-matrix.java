class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        boolean b=false;
        int row=matrix.length;
        int col=matrix[0].length;
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                if(matrix[i][j]==target)
                {
                    b=true;
                    return true;
                }
            }
        }
        if(b==false) 
        {
            return false;
        }
        return true;
    }
}