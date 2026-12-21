class Solution {
    public int diagonalSum(int[][] mat) 
    {
        if(mat == null || mat.length == 0)
        {
            return 0;
        }

        int sum = 0;
        int n = mat.length;
        for(int i = 0; i< mat.length; i++)
        {
            for(int j = 0 ;j< mat[i].length;j++)
            {
                if(i == j)
                {
                    sum = sum + mat[i][j];

                    if(i != n -1- i)
                    {
                        sum = sum + mat[i][n - 1- i];
                    }
                }
            }
        }
        return sum;
        
    }
}
