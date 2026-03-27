package assignment1;

/**
 * Implements Gaussian elimination with partial pivoting.
 * Reduces an augmented matrix to row echelon form in-place.
 * Supports any m x n matrix representing a system of linear equations.
 */
class GaussianElimination{
    public static void gaussianElimination(double[][] matrix){
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return;

        int h = 0, k = 0; // h = pivot row, k = pivot column
        int m = matrix.length;    // number of rows
        int n = matrix[0].length; // number of columns

        while (h < m && k < n){
            // find row with largest absolute value in column k (partial pivoting)
            int i_max = h;
            double max_val = Math.abs(matrix[h][k]);
            for (int i = h+1; i < m; i++){
                if (Math.abs(matrix[i][k]) > max_val){
                    max_val = Math.abs(matrix[i][k]);
                    i_max = i;
                }
            }
            if (matrix[i_max][k] == 0)
                k += 1; // no pivot in this column, move right
            else {
                // swap pivot row into position h
                double[] temp = matrix[h];
                matrix[h] = matrix[i_max];
                matrix[i_max] = temp;

                // eliminate entries below the pivot in column k
                for (int i = h+1; i < m; i++){
                    double f = matrix[i][k] / matrix[h][k]; // elimination factor
                    matrix[i][k] = 0;
                    for (int j = k+1; j < n; j++)
                        matrix[i][j] = matrix[i][j] - matrix[h][j] * f;
                }
                h += 1;
                k += 1;
            }
        }
    }
}

/**
 * Determines whether a chess piece threatens a target square.
 * Supports bishop (type 1), rook (type 2), and knight (type 3).
 * Positions are given as (x, y) coordinates on the board.
 */
class ChessThreat{
    public static boolean CheckThreats(int type, int x1, int y1, int x2, int y2){
        if (x1 == x2 && y1 == y2)
            return false;
        if (type == 1){ // bishop
            return Math.abs(x1 - x2) == Math.abs(y1 - y2);
        }
        else if (type == 2){ // rook
            return x1 == x2 || y1 == y2;
        }
        else if (type == 3){ // knight
            return ((y1+1 ==y2 || y1-1 ==y2) && (x1+2==x2 || x1-2 ==x2)) || ((y1+2 ==y2 || y1-2 ==y2) && (x1+1==x2 || x1-1 ==x2));
        }
        return false;
    }
}