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

            boolean found = false;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == letter) {
                    guessed[i] = letter;
                    found = true;
                }
            }

            if (!found) {
                System.out.println("That letter doesn't appear in the word");
            }

            attempts--;
        }

        System.out.println("Thanks for playing!");
        System.out.println("We'll see how well you did in the next stage");
    }
}