package TicTacToe;

import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter cells: ");
        String cells = scanner.nextLine();

        char[] field = cells.toCharArray();
        printField(field);

        while (true) {
            System.out.print("Enter the coordinates: ");
            String input = scanner.nextLine();
            String[] coords = input.split("\\s+");

            if (coords.length != 2) {
                System.out.println("You should enter numbers!");
                continue;
            }

            if (!isNumeric(coords[0]) || !isNumeric(coords[1])) {
                System.out.println("You should enter numbers!");
                continue;
            }

            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);

            if (x < 1 || x > 3 || y < 1 || y > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }

            int index = (3 - y) * 3 + (x - 1); // (1,1) → index 6, (3,3) → index 2
            if (field[index] != '_') {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }

            field[index] = 'X';
            break;
        }

        printField(field);
    }

    private static void printField(char[] f) {
        System.out.println("---------");
        System.out.println("| " + f[0] + " " + f[1] + " " + f[2] + " |");
        System.out.println("| " + f[3] + " " + f[4] + " " + f[5] + " |");
        System.out.println("| " + f[6] + " " + f[7] + " " + f[8] + " |");
        System.out.println("---------");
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