package ChatBot;

import java.time.Year;

public class ChatBot {
    public static void main(String[] args) {
        String botName = "Aid"; // Ви можете обрати інше ім'я
        int birthYear = Year.now().getValue(); // Поточний рік — 2025

        System.out.println("Hello! My name is " + botName + ".");
        System.out.println("I was created in " + birthYear + ".");
    }
}
