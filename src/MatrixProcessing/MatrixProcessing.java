package MatrixProcessing;

import java.util.Scanner;

public class MatrixProcessing {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            if (choice == 0) break;

            switch (choice) {
                case 1:
                    addMatricesMenu();
                    break;
                case 2:
                    multiplyByConstantMenu();
                    break;
                case 3:
                    multiplyMatricesMenu();
                    break;
                case 4:
                    transposeMenu();
                    break;
                case 5:
                    determinantMenu();
                    break;
                case 6:
                    inverseMenu();
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private static void showMenu() {
        System.out.println("1. Add matrices");
        System.out.println("2. Multiply matrix by a constant");
        System.out.println("3. Multiply matrices");
        System.out.println("4. Transpose matrix");
        System.out.println("5. Calculate a determinant");
        System.out.println("6. Inverse matrix");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    private static void inverseMenu() {
        System.out.println("Enter matrix size:");
        int n = scanner.nextInt(), m = scanner.nextInt();
        if (n != m) {
            System.out.println("This is not a square matrix!");
            return;
        }
        System.out.println("Enter matrix:");
        double[][] matrix = readMatrix(n, n);

        double det = calculateDeterminant(matrix);
        if (Math.abs(det) < 1e-10) {
            System.out.println("This matrix doesn't have an inverse.");
            return;
        }

        double[][] adjugate = getAdjugate(matrix);
        double[][] inverse = multiplyByConstant(adjugate, 1.0 / det);

        System.out.println("The result is:");
        printMatrix(inverse);
    }

    private static double[][] getAdjugate(double[][] matrix) {
        int n = matrix.length;
        double[][] cofactor = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double[][] minor = getMinor(matrix, i, j);
                double detMinor = calculateDeterminant(minor);
                cofactor[i][j] = Math.pow(-1, i + j) * detMinor;
            }
        }
        return transposeMain(cofactor);
    }

    private static void determinantMenu() {
        System.out.println("Enter matrix size:");
        int n = scanner.nextInt(), m = scanner.nextInt();
        if (n != m) {
            System.out.println("This is not a square matrix!");
            return;
        }
        System.out.println("Enter matrix:");
        double[][] matrix = readMatrix(n, n);
        double det = calculateDeterminant(matrix);
        System.out.println("The result is:");
        if (det == (long) det) {
            System.out.println((long) det);
        } else {
            System.out.printf("%.2f%n", det);
        }
    }

    private static double calculateDeterminant(double[][] matrix) {
        int n = matrix.length;
        if (n == 1) return matrix[0][0];
        if (n == 2) return matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];

        double det = 0;
        for (int col = 0; col < n; col++) {
            double[][] minor = getMinor(matrix, 0, col);
            det += Math.pow(-1, col) * matrix[0][col] * calculateDeterminant(minor);
        }
        return det;
    }

    private static double[][] getMinor(double[][] matrix, int excludeRow, int excludeCol) {
        int n = matrix.length - 1;
        double[][] minor = new double[n][n];
        int r = 0;
        for (int i = 0; i < matrix.length; i++) {
            if (i == excludeRow) continue;
            int c = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                if (j == excludeCol) continue;
                minor[r][c] = matrix[i][j];
                c++;
            }
            r++;
        }
        return minor;
    }

    private static void transposeMenu() {
        System.out.println("1. Main diagonal");
        System.out.println("2. Side diagonal");
        System.out.println("3. Vertical line");
        System.out.println("4. Horizontal line");
        System.out.print("Your choice: ");
        int type = scanner.nextInt();

        System.out.println("Enter matrix size:");
        int n = scanner.nextInt(), m = scanner.nextInt();
        System.out.println("Enter matrix:");
        double[][] matrix = readMatrix(n, m);

        double[][] result;
        switch (type) {
            case 1:
                result = transposeMain(matrix);
                break;
            case 2:
                result = transposeSide(matrix);
                break;
            case 3:
                result = transposeVertical(matrix);
                break;
            case 4:
                result = transposeHorizontal(matrix);
                break;
            default:
                return;
        }

        System.out.println("The result is:");
        printMatrix(result);
    }

    private static double[][] transposeMain(double[][] m) {
        int r = m.length, c = m[0].length;
        double[][] t = new double[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                t[j][i] = m[i][j];
        return t;
    }

    private static double[][] transposeSide(double[][] m) {
        int r = m.length, c = m[0].length;
        double[][] t = new double[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                t[c - 1 - j][r - 1 - i] = m[i][j];
        return t;
    }

    private static double[][] transposeVertical(double[][] m) {
        int r = m.length, c = m[0].length;
        double[][] t = new double[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                t[i][j] = m[i][c - 1 - j];
        return t;
    }

    private static double[][] transposeHorizontal(double[][] m) {
        int r = m.length, c = m[0].length;
        double[][] t = new double[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                t[i][j] = m[r - 1 - i][j];
        return t;
    }

    private static void addMatricesMenu() {
        System.out.println("Enter size of first matrix:");
        int r1 = scanner.nextInt(), c1 = scanner.nextInt();
        System.out.println("Enter first matrix:");
        double[][] A = readMatrix(r1, c1);

        System.out.println("Enter size of second matrix:");
        int r2 = scanner.nextInt(), c2 = scanner.nextInt();
        System.out.println("Enter second matrix:");
        double[][] B = readMatrix(r2, c2);

        if (r1 != r2 || c1 != c2) {
            System.out.println("The operation cannot be performed.");
        } else {
            System.out.println("The result is:");
            printMatrix(addMatrices(A, B));
        }
    }

    private static void multiplyByConstantMenu() {
        System.out.println("Enter size of matrix:");
        int r = scanner.nextInt(), c = scanner.nextInt();
        System.out.println("Enter matrix:");
        double[][] m = readMatrix(r, c);
        System.out.println("Enter constant:");
        double k = scanner.nextDouble();
        System.out.println("The result is:");
        printMatrix(multiplyByConstant(m, k));
    }

    private static void multiplyMatricesMenu() {
        System.out.println("Enter size of first matrix:");
        int r1 = scanner.nextInt(), c1 = scanner.nextInt();
        System.out.println("Enter first matrix:");
        double[][] A = readMatrix(r1, c1);

        System.out.println("Enter size of second matrix:");
        int r2 = scanner.nextInt(), c2 = scanner.nextInt();
        System.out.println("Enter second matrix:");
        double[][] B = readMatrix(r2, c2);

        if (c1 != r2) {
            System.out.println("The operation cannot be performed.");
        } else {
            System.out.println("The result is:");
            printMatrix(multiplyMatrices(A, B));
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

    private static double[][] multiplyByConstant(double[][] matrix, double k) {
        int r = matrix.length, c = matrix[0].length;
        double[][] res = new double[r][c];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                res[i][j] = matrix[i][j] * k;
        return res;
    }

    private static double[][] multiplyMatrices(double[][] a, double[][] b) {
        int r1 = a.length, c1 = a[0].length;
        int c2 = b[0].length;
        double[][] res = new double[r1][c2];
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }

    private static void printMatrix(double[][] m) {
        for (double[] row : m) {
            for (double val : row) {
                if (val == (long) val) System.out.print((long) val + " ");
                else System.out.printf("%.2f ", val);
            }
            System.out.println();
        }
    }
}