import java.util.*;

class TaxCalculator {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        homePage();
    }

    public static void homePage() {
        clearConsole();
        System.out.println("                                                                 __  ______  ________ ________");
        System.out.println("                                                                |  \\/      \\|        |        \\");
        System.out.println("                                                                 \\$|  $$$$$$| $$$$$$$$\\$$$$$$$$");
        System.out.println("                                                                |  | $$   \\$| $$__      | $$");
        System.out.println("                                                                | $| $$     | $$  \\     | $$");
        System.out.println("                                                                | $| $$  __| $$$$$      | $$");
        System.out.println("                                                                | $| $$__/  | $$______  | $$");
        System.out.println("                                                                | $$\\$$    $| $$      \\ | $$");
        System.out.println("                                                                 \\$$ \\$$$$$$ \\$$$$$$$$   \\$$");
        
        System.out.println("\n");
        System.out.println("\n");
        
        System.out.println(" ________              __    __     ______               __            ______      _   _    _                     ________       ______       _______");
		System.out.println("|__    __|     /\\      \\ \\  / /    / _____|      /\\     |  |          /  ____|    | | | |  | |            /\\      |__   __|     /  ___ \\      |  ___ \\");  
		System.out.println("   |  |       /  \\      \\ \\/ /    |  |          /  \\    |  |         |  |         | | | |  | |           /  \\        | |       |  |  |  |     | |___) |");
		System.out.println("   |  |      / /\\ \\      >  <     |  |         / /\\ \\   |  |         |  |         | | | |  | |          / /\\ \\       | |       |  |  |  |     |  __  /");
		System.out.println("   |  |     /  ___ \\    / _ \\     |  |_____   /  ___ \\  |  |______   |  |____     | |_| |  | |_____    / ____ \\      | |       |  |__|  |     | |  \\ \\");
		System.out.println("   |__|    /_/    \\_\\  /_/ \\_\\     \\_______| /_/    \\_\\ |________|    \\______|     \\___/   |_______|  /_/    \\_\\     |_|        \\______/      |_|   \\_\\");
        System.out.println();
        System.out.println("========================================================================================================================================================");
        System.out.println();
        
        System.out.println("\t [1] Withholding Tax\n");
        System.out.println("\t [2] Payable Tax\n");
        System.out.println("\t [3] Income Tax\n");
        System.out.println("\t [4] Social Security Contribution Levy (SSCL) Tax\n");
        System.out.println("\t [5] Leasing Payment\n");
        System.out.println("\t [6] Exit\n");
        System.out.print("Enter an option to continue -> ");

        int option = input.nextInt();
        switch (option) {
            case 1:
                withholdingTaxMenu();
                break;
            case 2:
                calculatePayableTax();
                break;
            case 3:
                calculateIncomeTax();
                break;
            case 4:
                calculateSSCLTax();
                break;
            case 5:
                leasingPaymentMenu();
                break;
            case 6:
                System.exit(0);
                break;
            default:
                homePage();
                break;
        }
    }

    public static void withholdingTaxMenu() {
        clearConsole();
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("|                            WITHHOLDING TAX                            |");
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("\n\t[1] Rent Tax");
        System.out.println("\t[2] Bank Interest Tax");
        System.out.println("\t[3] Dividend Tax");
        System.out.println("\t[4] Exit");
        System.out.print("\nEnter an option to continue -> ");

        int option = input.nextInt();
        switch (option) {
            case 1:
                calculateRentTax();
                break;
            case 2:
                calculateBankInterestTax();
                break;
            case 3:
                calculateDividendTax();
                break;
            case 4:
                homePage();
                break;
            default:
                withholdingTaxMenu();
                break;
        }
    }

    public static void calculateRentTax() {
        while (true) {
            clearConsole();
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.println("|                               RENT TAX                                |");
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.print("\nEnter your rent\t\t: ");
            double rent = input.nextDouble();

            if (rent < 0) {
                System.out.println("\n\tInvalid input...");
                System.out.print("\nDo you want to enter the correct value again (Y/N): ");
                if (input.next().equalsIgnoreCase("Y")) continue; else homePage();
            }

            if (rent <= 100000) {
                System.out.println("\n\tYou don't have to pay rent tax...");
            } else {
                double tax = (rent - 100000) * 0.10;
                System.out.printf("\n\tYou have to pay Rent Tax : %.2f\n", tax);
            }

            System.out.print("\nDo you want to calculate another Rent Tax (Y/N) : ");
            if (input.next().equalsIgnoreCase("N")) homePage();
        }
    }

    public static void calculateBankInterestTax() {
        while (true) {
            clearConsole();
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.println("|                           BANK INTEREST TAX                           |");
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.print("\nEnter your bank interest per year : ");
            double interest = input.nextDouble();

            if (interest < 0) {
                System.out.println("\n\tInvalid input...");
                System.out.print("\nDo you want to enter the correct value again (Y/N): ");
                if (input.next().equalsIgnoreCase("Y")) continue; else homePage();
            }

            double tax = interest * 0.05;
            System.out.printf("\n\tYou have to pay Bank Interest Tax per year : %.2f\n", tax);

            System.out.print("\nDo you want to calculate another Bank Interest Tax (Y/N) : ");
            if (input.next().equalsIgnoreCase("N")) homePage();
        }
    }

    public static void calculateDividendTax() {
        while (true) {
            clearConsole();
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.println("|                             DIVIDEND TAX                              |");
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.print("\nEnter your total dividend per year : ");
            double dividend = input.nextDouble();

            if (dividend < 0) {
                System.out.println("\n\tInvalid input...");
                System.out.print("\nDo you want to enter the correct value again (Y/N): ");
                if (input.next().equalsIgnoreCase("Y")) continue; else homePage();
            }

            if (dividend <= 100000) {
                System.out.println("\n\tYou don't have to pay Dividend Tax...");
            } else {
                double tax = (dividend - 100000) * 0.14;
                System.out.printf("\n\tYou have to pay Dividend Tax per year : %.2f\n", tax);
            }

            System.out.print("\nDo you want to calculate another Dividend Tax (Y/N) : ");
            if (input.next().equalsIgnoreCase("N")) homePage();
        }
    }

    public static void calculatePayableTax() {
        while (true) {
            clearConsole();
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.println("|                               PAYABLE TAX                             |");
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.print("\nEnter your employee payment per month : ");
            double income = input.nextDouble();

            if (income < 0) {
                System.out.print("\n\tInvalid input... Do you want to try again (Y/N): ");
                if (input.next().equalsIgnoreCase("Y")) continue; else homePage();
            }

            double tax = 0;
            if (income > 100000) {
                double remaining = income - 100000;
                if (remaining > 0) { double slab = Math.min(remaining, 41667); tax += slab * 0.06; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 41667); tax += slab * 0.12; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 41667); tax += slab * 0.18; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 41667); tax += slab * 0.24; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 41667); tax += slab * 0.30; remaining -= slab; }
                if (remaining > 0) { tax += remaining * 0.36; }
                System.out.printf("\n\tYou have to pay Payable Tax per month : %.2f\n", tax);
            } else {
                System.out.println("\n\tYou don't have to pay Payable Tax...");
            }

            System.out.print("\nDo you want to calculate another Payable Tax (Y/N) : ");
            if (input.next().equalsIgnoreCase("N")) homePage();
        }
    }

    public static void calculateIncomeTax() {
        while (true) {
            clearConsole();
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.println("|                                INCOME TAX                             |");
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.print("\nEnter your total income per year : ");
            double annualIncome = input.nextDouble();

            if (annualIncome < 0) {
                System.out.print("\n\tInvalid input... Do you want to try again (Y/N): ");
                if (input.next().equalsIgnoreCase("Y")) continue; else homePage();
            }

            double tax = 0;
            if (annualIncome > 1200000) {
                double remaining = annualIncome - 1200000;
                if (remaining > 0) { double slab = Math.min(remaining, 500000); tax += slab * 0.06; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 500000); tax += slab * 0.12; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 500000); tax += slab * 0.18; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 500000); tax += slab * 0.24; remaining -= slab; }
                if (remaining > 0) { double slab = Math.min(remaining, 500000); tax += slab * 0.30; remaining -= slab; }
                if (remaining > 0) { tax += remaining * 0.36; }
                System.out.printf("\n\tYou have to pay Income Tax per year : %.2f\n", tax);
            } else {
                System.out.println("\n\tYou don't have to pay Income Tax...");
            }

            System.out.print("\nDo you want to calculate another Income Tax (Y/N) : ");
            if (input.next().equalsIgnoreCase("N")) homePage();
        }
    }

    public static void calculateSSCLTax() {
        while (true) {
            clearConsole();
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.println("|             SOCIAL SECURITY CONTRIBUTION LEVY (SSCL) TAX              |");
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.print("\nEnter value of Good or Service : ");
            double value = input.nextDouble();

            if (value < 0) {
                System.out.print("\n\tInvalid input... Do you want to try again (Y/N): ");
                if (input.next().equalsIgnoreCase("Y")) continue; else homePage();
            }

            double saleTax = value * 0.025; 
            double vat = (value + saleTax) * 0.15; 
            double totalTax = saleTax + vat;

            System.out.printf("\n\tYou have to pay SSCL Tax : %.2f\n", totalTax);

            System.out.print("\nDo you want to calculate another SSCL Tax (Y/N) : ");
            if (input.next().equalsIgnoreCase("N")) homePage();
        }
    }

    public static void leasingPaymentMenu() {
        clearConsole();
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("|                            LEASING PAYMENT                            |");
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("\n\t[1] Calculate Monthly Installment");
        System.out.println("\t[2] Search Leasing Category");
        System.out.println("\t[3] Find Leasing Amount");
        System.out.println("\t[4] Exit");
        System.out.print("\nEnter an option to continue -> ");

        int option = input.nextInt();
        switch (option) {
            case 1:
                calculateMonthlyInstallment();
                break;
            case 2:
                searchLeasingCategory();
                break;
            case 3:
                findLeasingAmount();
                break;
            case 4:
                homePage();
                break;
            default:
                leasingPaymentMenu();
                break;
        }
    }

    public static void calculateMonthlyInstallment() {
        while (true) {
            clearConsole();
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.println("|                     CALCULATE MONTHLY INSTALLMENT                     |");
            System.out.println("+-----------------------------------------------------------------------+");
            System.out.print("\nEnter lease amount\t\t: ");
            double amount = input.nextDouble();
            if (amount < 0) { System.out.println("\nInvalid input."); continue; }

            System.out.print("Enter annual interest rate\t: ");
            double rate = input.nextDouble();
            System.out.print("Enter number of years\t\t: ");
            int years = input.nextInt();

            if (years > 5) {
                System.out.println("\n\tInvalid number of years... Max is 5 years.");
                System.out.print("\nDo you want to try again (Y/N): ");
                if (input.next().equalsIgnoreCase("Y")) continue; else homePage();
            }

            double monthlyInstallment = calculateLease(amount, rate, years);
            System.out.printf("\n\tYour monthly installment : %.2f\n", monthlyInstallment);

            System.out.print("\nDo you want to calculate another installment (Y/N) : ");
            if (input.next().equalsIgnoreCase("N")) homePage();
        }
    }

    public static void searchLeasingCategory() {
        clearConsole();
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("|                        SEARCH LEASING CATEGORY                        |");
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.print("\nEnter lease amount\t\t: ");
        double amount = input.nextDouble();
        System.out.print("Enter annual interest rate\t: ");
        double rate = input.nextDouble();

        System.out.printf("\n\tYour monthly installment for 3 years: %.2f", calculateLease(amount, rate, 3));
        System.out.printf("\n\tYour monthly installment for 4 years: %.2f", calculateLease(amount, rate, 4));
        System.out.printf("\n\tYour monthly installment for 5 years: %.2f\n", calculateLease(amount, rate, 5));

        System.out.print("\nPress any key to return to Main Menu...");
        input.next();
        homePage();
    }

    public static void findLeasingAmount() {
        clearConsole();
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("|                          FIND LEASING AMOUNT                          |");
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.print("\nEnter monthly lease payment amount you can pay\t: ");
        double installment = input.nextDouble();
        System.out.print("Enter annual interest rate\t\t\t: ");
        double annualRate = input.nextDouble();
        System.out.print("Enter number of years\t\t\t\t: ");
        int years = input.nextInt();

        double i = (annualRate / 100) / 12;
        int n = years * 12;
        double amount = installment * (1 - Math.pow(1 + i, -n)) / i; 

        System.out.printf("\n\tTotal leasing amount you can get : %.2f\n", amount);
        System.out.print("\nPress any key to return to Main Menu...");
        input.next();
        homePage();
    }

    public static double calculateLease(double amount, double annualRate, int years) {
        double i = (annualRate / 100) / 12;
        int n = years * 12;
        return (amount * i) / (1 - (1 / Math.pow(1 + i, n))); 
    }

    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) { 
            for (int j = 0; j < 50; j++) System.out.println();
        }
    }
}
