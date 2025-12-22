package TicTacToe;

import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter cells: ");
        String cells = scanner.nextLine();

        printField(cells);
        String result = analyzeGame(cells);
        if (!result.isEmpty()) {
            System.out.println(result);
        }
    }

    private static void printField(String s) {
        System.out.println("---------");
        System.out.println("| " + s.charAt(0) + " " + s.charAt(1) + " " + s.charAt(2) + " |");
        System.out.println("| " + s.charAt(3) + " " + s.charAt(4) + " " + s.charAt(5) + " |");
        System.out.println("| " + s.charAt(6) + " " + s.charAt(7) + " " + s.charAt(8) + " |");
        System.out.println("---------");
    }

    private static String analyzeGame(String s) {
        int xCount = 0, oCount = 0;
        for (char c : s.toCharArray()) {
            if (c == 'X') xCount++;
            else if (c == 'O') oCount++;
        }

        if (Math.abs(xCount - oCount) > 1) {
            return "Impossible";
        }

        boolean xWins = checkWin(s, 'X');
        boolean oWins = checkWin(s, 'O');

        if (xWins && oWins) {
            return "Impossible";
        }

        if (xWins) return "X wins";
        if (oWins) return "O wins";

        if (!s.contains("_")) {
            return "Draw";
        }

        return "Game not finished";
    }

    private static boolean checkWin(String s, char player) {
        for (int i = 0; i < 3; i++) {
            if (s.charAt(i * 3) == player &&
                    s.charAt(i * 3 + 1) == player &&
                    s.charAt(i * 3 + 2) == player) return true;
        }
        for (int i = 0; i < 3; i++) {
            if (s.charAt(i) == player &&
                    s.charAt(i + 3) == player &&
                    s.charAt(i + 6) == player) return true;
        }
        if (s.charAt(0) == player && s.charAt(4) == player && s.charAt(8) == player) return true;
        if (s.charAt(2) == player && s.charAt(4) == player && s.charAt(6) == player) return true;
        return false;
    }
}