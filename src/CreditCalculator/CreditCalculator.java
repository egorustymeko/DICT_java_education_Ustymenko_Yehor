package CreditCalculator;

import java.util.Scanner;
import java.lang.Math;

public class CreditCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What do you want to calculate?");
        System.out.println("type \"n\" for number of monthly payments,");
        System.out.println("type \"a\" for annuity monthly payment amount,");
        System.out.println("type \"p\" for loan principal:");
        String choice = scanner.next();

        if (choice.equals("n")) {
            System.out.println("Enter the loan principal:");
            double principal = scanner.nextDouble(); // ✅ Використовуйте nextDouble()
            System.out.println("Enter the monthly payment:");
            double payment = scanner.nextDouble();
            System.out.println("Enter the loan interest:");
            double interest = scanner.nextDouble();

            double i = interest / (12 * 100);
            double n = Math.log(payment / (payment - i * principal)) / Math.log(1 + i);
            int months = (int) Math.ceil(n);

            int years = months / 12;
            int remainingMonths = months % 12;

            StringBuilder result = new StringBuilder("It will take ");
            if (years > 0) {
                result.append(years).append(years == 1 ? " year" : " years");
                if (remainingMonths > 0) result.append(" and ");
            }
            if (remainingMonths > 0) {
                result.append(remainingMonths).append(remainingMonths == 1 ? " month" : " months");
            }
            result.append(" to repay this loan!");
            System.out.println(result.toString());

        } else if (choice.equals("a")) {
            System.out.println("Enter the loan principal:");
            double principal = scanner.nextDouble();
            System.out.println("Enter the number of periods:");
            int periods = scanner.nextInt(); // ✅ Це ціле число
            System.out.println("Enter the loan interest:");
            double interest = scanner.nextDouble();

            double i = interest / (12 * 100);
            double payment = principal * (i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1);
            int monthlyPayment = (int) Math.ceil(payment); // Округлюємо вгору

            System.out.println("Your monthly payment = " + monthlyPayment + "!");

        } else if (choice.equals("p")) {
            System.out.println("Enter the annuity payment:");
            double payment = scanner.nextDouble();
            System.out.println("Enter the number of periods:");
            int periods = scanner.nextInt();
            System.out.println("Enter the loan interest:");
            double interest = scanner.nextDouble();

            double i = interest / (12 * 100);
            double principal = payment / ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));
            int loanPrincipal = (int) Math.floor(principal); // Округлюємо вниз

            System.out.println("Your loan principal = " + loanPrincipal + "!");
        }

        scanner.close();
    }
}