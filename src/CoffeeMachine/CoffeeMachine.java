package CoffeeMachine;

import java.util.Scanner;

public class CoffeeMachine {
    private static final int WATER_PER_CUP = 200;
    private static final int MILK_PER_CUP = 50;
    private static final int BEANS_PER_CUP = 15;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Write how many cups of coffee you will need:");
        int cups = scanner.nextInt();

        int waterNeeded = cups * WATER_PER_CUP;
        int milkNeeded = cups * MILK_PER_CUP;
        int beansNeeded = cups * BEANS_PER_CUP;

        System.out.println("For " + cups + " cups of coffee you will need:");
        System.out.println(waterNeeded + " ml of water");
        System.out.println(milkNeeded + " ml of milk");
        System.out.println(beansNeeded + " g of coffee beans");
    }
}