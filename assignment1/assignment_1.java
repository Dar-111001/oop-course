package assignment1;

class GaussianElimination{
    public static void gaussianElimination(double[][] matrix){
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0)
            return;

        int h = 0, k = 0;
        int m = matrix.length;
        int n = matrix[0].length;

        while (h < m && k < n){
            int i_max = h;
            double max_val = Math.abs(matrix[h][k]);
            for (int i = h+1; i < m; i++){
                if (Math.abs(matrix[i][k]) > max_val){
                    max_val = Math.abs(matrix[i][k]);
                    i_max = i;
                }
            }
            if (matrix[i_max][k] == 0)
                k += 1;
            else {
                double[] temp = matrix[h];
                matrix[h] = matrix[i_max];
                matrix[i_max] = temp;

                for (int i = h+1; i < m; i++){
                    double f = matrix[i][k] / matrix[h][k];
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