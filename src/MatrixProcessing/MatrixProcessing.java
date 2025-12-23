package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int rowsA = scanner.nextInt();
        int colsA = scanner.nextInt();
        double[][] A = readMatrix(rowsA, colsA);

        int rowsB = scanner.nextInt();
        int colsB = scanner.nextInt();
        double[][] B = readMatrix(rowsB, colsB);

        if (rowsA != rowsB || colsA != colsB) {
            System.out.println("ERROR");
        } else {
            double[][] result = addMatrices(A, B);
            printMatrix(result);
        }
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

    private static double[][] addMatrices(double[][] a, double[][] b) {
        int r = a.length, c = a[0].length;
        double[][] res = new double[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                res[i][j] = a[i][j] + b[i][j];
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