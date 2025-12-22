package TicTacToe;

import java.util.Scanner;

public class TicTacToe {
    private static char[] field = {'_', '_', '_', '_', '_', '_', '_', '_', '_'};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printField();

        char currentPlayer = 'X';

        while (true) {
            System.out.print("Enter the coordinates: ");
            String input = scanner.nextLine();
            String[] coords = input.split("\\s+");

            if (coords.length != 2 || !isNumeric(coords[0]) || !isNumeric(coords[1])) {
                System.out.println("You should enter numbers!");
                continue;
            }

            int row = Integer.parseInt(coords[0]);  // спочатку рядок
            int col = Integer.parseInt(coords[1]);  // потім стовпець

            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            int index = (row - 1) * 3 + (col - 1);  // новий спосіб обчислення індексу

            if (field[index] != '_') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            field[index] = currentPlayer;
            printField();

            String result = analyzeGame();
            if (result.equals("X wins") || result.equals("O wins") || result.equals("Draw")) {
                System.out.println(result);
                break;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    private static void printField() {
        System.out.println("---------");
        System.out.println("| " + field[0] + " " + field[1] + " " + field[2] + " |");
        System.out.println("| " + field[3] + " " + field[4] + " " + field[5] + " |");
        System.out.println("| " + field[6] + " " + field[7] + " " + field[8] + " |");
        System.out.println("---------");
    }

    private static String analyzeGame() {
        int xCount = 0, oCount = 0;
        for (char c : field) {
            if (c == 'X') xCount++;
            else if (c == 'O') oCount++;
        }

        if (Math.abs(xCount - oCount) > 1) {
            return "Impossible";
        }

        boolean xWins = checkWin('X');
        boolean oWins = checkWin('O');

        if (xWins && oWins) return "Impossible";
        if (xWins) return "X wins";
        if (oWins) return "O wins";
        if (!new String(field).contains("_")) return "Draw";

        return "Game not finished";
    }

    private static boolean checkWin(char player) {
        // Рядки
        for (int i = 0; i < 3; i++) {
            if (field[i * 3] == player && field[i * 3 + 1] == player && field[i * 3 + 2] == player)
                return true;
        }
        // Стовпці
        for (int i = 0; i < 3; i++) {
            if (field[i] == player && field[i + 3] == player && field[i + 6] == player)
                return true;
        }
        // Діагоналі
        return (field[0] == player && field[4] == player && field[8] == player) ||
                (field[2] == player && field[4] == player && field[6] == player);
    }

    private static boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}