package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    private static int water = 400;
    private static int milk = 540;
    private static int beans = 120;
    private static int cups = 9;
    private static int money = 550;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printState();

        System.out.println("Write action (buy, fill, take):");
        String action = scanner.next();

        switch (action) {
            case "buy":
                System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino:");
                int choice = scanner.nextInt();
                buyCoffee(choice);
                break;
            case "fill":
                fillMachine(scanner);
                break;
            case "take":
                takeMoney();
                break;
        }

        printState();
    }

    private static void buyCoffee(int choice) {
        switch (choice) {
            case 1: // espresso
                water -= 250;
                beans -= 16;
                money += 4;
                cups--;
                break;
            case 2: // latte
                water -= 350;
                milk -= 75;
                beans -= 20;
                money += 7;
                cups--;
                break;
            case 3: // cappuccino
                water -= 200;
                milk -= 100;
                beans -= 12;
                money += 6;
                cups--;
                break;
        }
    }

    private static void fillMachine(Scanner scanner) {
        System.out.println("Write how many ml of water you want to add:");
        water += scanner.nextInt();
        System.out.println("Write how many ml of milk you want to add:");
        milk += scanner.nextInt();
        System.out.println("Write how many grams of coffee beans you want to add:");
        beans += scanner.nextInt();
        System.out.println("Write how many disposable coffee cups you want to add:");
        cups += scanner.nextInt();
    }

    private static void takeMoney() {
        System.out.println("I gave you " + money);
        money = 0;
    }

    private static void printState() {
        System.out.println("\nThe coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(beans + " of coffee beans");
        System.out.println(cups + " of disposable cups");
        System.out.println(money + " of money\n");
    }
}