package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    private static final int WATER_PER_CUP = 200;
    private static final int MILK_PER_CUP = 50;
    private static final int BEANS_PER_CUP = 15;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write how many ml of water the coffee machine has:");
        int water = scanner.nextInt();
        System.out.println("Write how many ml of milk the coffee machine has:");
        int milk = scanner.nextInt();
        System.out.println("Write how many grams of coffee beans the coffee machine has:");
        int beans = scanner.nextInt();
        System.out.println("Write how many cups of coffee you will need:");
        int neededCups = scanner.nextInt();

        int maxCups = Math.min(water / WATER_PER_CUP,
                Math.min(milk / MILK_PER_CUP, beans / BEANS_PER_CUP));

        if (maxCups == neededCups) {
            System.out.println("Yes, I can make that amount of coffee");
        } else if (maxCups > neededCups) {
            System.out.println("Yes, I can make that amount of coffee (and even " +
                    (maxCups - neededCups) + " more than that)");
        } else {
            System.out.println("No, I can make only " + maxCups + " cups of coffee");
        }
    }
}