package Hangman;

import java.util.*;

public class Hangman {
    private static final List<String> WORDS = Arrays.asList("python", "java", "javascript", "kotlin");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String word = WORDS.get(random.nextInt(WORDS.size()));

        StringBuilder hint = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            if (i < 2) {
                hint.append(word.charAt(i));
            } else {
                hint.append('-');
            }
        }

        System.out.println("HANGMAN");
        System.out.print("Guess the word " + hint + ": ");
        String guess = scanner.nextLine();

        if (guess.equals(word)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }
    }
}