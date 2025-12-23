package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();
        double[][] matrix = readMatrix(rows, cols);
        double constant = scanner.nextDouble();

        double[][] result = multiplyByConstant(matrix, constant);
        printMatrix(result);
    }

    private static double[][] readMatrix(int rows, int cols) {
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextDouble();
            }
        }
        return matrix;
    }

    private static double[][] multiplyByConstant(double[][] matrix, double k) {
        int r = matrix.length, c = matrix[0].length;
        double[][] res = new double[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                res[i][j] = matrix[i][j] * k;
        return res;
    }

    private static void printMatrix(double[][] m) {
        for (double[] row : m) {
            for (double val : row) {
                if (val == (long) val) System.out.print((long) val + " ");
                else System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}