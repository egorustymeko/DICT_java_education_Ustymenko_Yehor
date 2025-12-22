package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    private int water = 400;
    private int milk = 540;
    private int beans = 120;
    private int cups = 9;
    private int money = 550;

    public static void main(String[] args) {
        CoffeeMachine machine = new CoffeeMachine();
        machine.run();
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Write action (buy, fill, take, remaining, exit):");
            String action = scanner.next();
            processAction(action, scanner);
            if ("exit".equals(action)) break;
        }
    }

    public void processAction(String action, Scanner scanner) {
        switch (action) {
            case "buy":
                buy(scanner);
                break;
            case "fill":
                fill(scanner);
                break;
            case "take":
                take();
                break;
            case "remaining":
                remaining();
                break;
        }
    }

    private void buy(Scanner scanner) {
        System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino, back – to main menu:");
        String choice = scanner.next();
        if ("back".equals(choice)) return;

        int type = Integer.parseInt(choice);
        if (!hasEnough(type)) {
            System.out.println("Sorry, not enough resources!");
            return;
        }
        System.out.println("I have enough resources, making you a coffee!");
        makeCoffee(type);
    }

    private boolean hasEnough(int type) {
        switch (type) {
            case 1: return water >= 250 && beans >= 16 && cups >= 1;
            case 2: return water >= 350 && milk >= 75 && beans >= 20 && cups >= 1;
            case 3: return water >= 200 && milk >= 100 && beans >= 12 && cups >= 1;
            default: return false;
        }
    }

    private void makeCoffee(int type) {
        switch (type) {
            case 1: water -= 250; beans -= 16; money += 4; cups--; break;
            case 2: water -= 350; milk -= 75; beans -= 20; money += 7; cups--; break;
            case 3: water -= 200; milk -= 100; beans -= 12; money += 6; cups--; break;
        }
    }

    private void fill(Scanner scanner) {
        System.out.println("Write how many ml of water do you want to add:");
        water += scanner.nextInt();
        System.out.println("Write how many ml of milk do you want to add:");
        milk += scanner.nextInt();
        System.out.println("Write how many grams of coffee beans do you want to add:");
        beans += scanner.nextInt();
        System.out.println("Write how many disposable cups of coffee do you want to add:");
        cups += scanner.nextInt();
    }

    private void take() {
        System.out.println("I gave you " + money);
        money = 0;
    }

    private void remaining() {
        System.out.println("\nThe coffee machine has:");
        System.out.println(water + " of water");
        System.out.println(milk + " of milk");
        System.out.println(beans + " of coffee beans");
        System.out.println(cups + " of disposable cups");
        System.out.println(money + " of money\n");
    }
}