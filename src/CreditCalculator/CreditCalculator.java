package CreditCalculator;

public class CreditCalculator {
    public static void main(String[] args) {
        String type = System.getProperty("type");
        String principalStr = System.getProperty("principal");
        String periodsStr = System.getProperty("periods");
        String interestStr = System.getProperty("interest");
        String paymentStr = System.getProperty("payment");

        // Перевірка наявності type
        if (type == null || (!type.equals("annuity") && !type.equals("diff"))) {
            System.out.println("Incorrect parameters");
            return;
        }

        // Перевірка обов'язкового interest
        if (interestStr == null) {
            System.out.println("Incorrect parameters");
            return;
        }

        double principal = principalStr != null ? Double.parseDouble(principalStr) : -1;
        int periods = periodsStr != null ? Integer.parseInt(periodsStr) : -1;
        double interest = Double.parseDouble(interestStr);
        double payment = paymentStr != null ? Double.parseDouble(paymentStr) : -1;

        // Перевірка від'ємних значень
        if ((principalStr != null && principal <= 0) ||
                (periodsStr != null && periods <= 0) ||
                interest <= 0 ||
                (paymentStr != null && payment <= 0)) {
            System.out.println("Incorrect parameters");
            return;
        }

        double i = interest / (12 * 100);

        if (type.equals("diff")) {
            // Для diff не дозволяється вказувати payment
            if (paymentStr != null) {
                System.out.println("Incorrect parameters");
                return;
            }
            if (principalStr == null || periodsStr == null || interestStr == null) {
                System.out.println("Incorrect parameters");
                return;
            }

            long totalPaid = 0;
            for (int m = 1; m <= periods; m++) {
                double diffPayment = principal / periods + i * (principal - (principal * (m - 1)) / periods);
                int paymentRounded = (int) Math.ceil(diffPayment);
                totalPaid += paymentRounded;
                System.out.println("Month " + m + ": payment is " + paymentRounded);
            }
            long overpayment = totalPaid - (long) principal;
            System.out.println("Overpayment = " + overpayment);

        } else if (type.equals("annuity")) {
            int validInputs = 0;
            if (principalStr != null) validInputs++;
            if (periodsStr != null) validInputs++;
            if (paymentStr != null) validInputs++;
            if (interestStr != null) validInputs++;

            if (validInputs < 3) {
                System.out.println("Incorrect parameters");
                return;
            }

            if (principalStr == null) {
                // шукаємо principal
                double P = payment / ((i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1));
                long loanPrincipal = (long) Math.floor(P);
                System.out.println("Your loan principal = " + loanPrincipal + "!");
                long overpayment = (long) (payment * periods - loanPrincipal);
                System.out.println("Overpayment = " + overpayment);
            } else if (periodsStr == null) {
                // шукаємо periods
                double n = Math.log(payment / (payment - i * principal)) / Math.log(1 + i);
                int months = (int) Math.ceil(n);
                int years = months / 12;
                int remainingMonths = months % 12;
                StringBuilder msg = new StringBuilder("It will take ");
                if (years > 0) {
                    msg.append(years).append(years == 1 ? " year" : " years");
                    if (remainingMonths > 0) msg.append(" and ");
                }
                if (remainingMonths > 0) {
                    msg.append(remainingMonths).append(remainingMonths == 1 ? " month" : " months");
                }
                msg.append(" to repay this loan!");
                System.out.println(msg.toString());
                long overpayment = (long) (payment * months - principal);
                System.out.println("Overpayment = " + overpayment);
            } else if (paymentStr == null) {
                // шукаємо payment
                double A = principal * (i * Math.pow(1 + i, periods)) / (Math.pow(1 + i, periods) - 1);
                long monthlyPayment = (long) Math.ceil(A);
                System.out.println("Your monthly payment = " + monthlyPayment + "!");
                long overpayment = monthlyPayment * periods - (long) principal;
                System.out.println("Overpayment = " + overpayment);
            }
        }
    }
}