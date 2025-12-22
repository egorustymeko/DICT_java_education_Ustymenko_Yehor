package Hangman;

import java.util.*;

public class Hangman {
    private static final List<String> WORDS = Arrays.asList("python", "java", "javascript", "kotlin");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String word = WORDS.get(random.nextInt(WORDS.size()));

        char[] guessed = new char[word.length()];
        Arrays.fill(guessed, '-');

        int attempts = 8;

        System.out.println("HANGMAN");

        while (attempts > 0) {
            System.out.println(new String(guessed));
            System.out.print("Input a letter: ");
            char letter = scanner.nextLine().charAt(0);

            if (word.indexOf(letter) == -1) {
                System.out.println("That letter doesn't appear in the word");
                attempts--;
            } else if (new String(guessed).indexOf(letter) != -1) {
                System.out.println("No improvements");
                attempts--;
            } else {
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == letter) {
                        guessed[i] = letter;
                    }
                }
            }

            if (new String(guessed).equals(word)) {
                System.out.println("You guessed the word!");
                System.out.println("You survived!");
                return;
            }
        }

        System.out.println("You lost!");
    }
}