import java.util.Scanner;

public class ElectricityBill {

    static double energyCharge(int units) {
        double bill = 0;
        if (units <= 100) {
            bill = units * 3.0;
        } else if (units <= 200) {
            bill = 100 * 3.0 + (units - 100) * 4.5;
        } else if (units <= 400) {
            bill = 100 * 3.0 + 100 * 4.5 + (units - 200) * 6.0;
        } else {
            bill = 100 * 3.0 + 100 * 4.5 + 200 * 6.0 + (units - 400) * 7.5;
        }
        return bill;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Consumer category (domestic/commercial/industrial): ");
        String category = sc.next().toLowerCase();

        double fixedCharge = switch (category) {
            case "domestic" -> 50;
            case "commercial" -> 150;
            case "industrial" -> 300;
            default -> 0;
        };
        if (fixedCharge == 0) {
            System.out.println("Invalid category");
            return;
        }

        System.out.print("Late payment? (yes/no): ");
        String late = sc.next();
        System.out.print("Paid online? (yes/no): ");
        String online = sc.next();

        int[] units = new int[12];
        int count = 0;
        int reading;
        do {
            System.out.print("Enter units used in month " + (count + 1) + " (0 to stop): ");
            reading = sc.nextInt();
            if (reading < 0) {
                System.out.println("Negative units not allowed");
            } else if (reading > 0) {
                units[count] = reading;
                count++;
            }
        } while (reading != 0 && count < 12);
        System.out.println("\n12-MONTH STATEMENT (" + category + ")");
        System.out.println("Month\tUnits\tEnergy\tFixed\tSurcharge\tRebate\tTotal");

        double yearTotal = 0;
        for (int m = 1; m <= 12; m++) {
            int u = units[m - 1];
            double energy = energyCharge(u);

            double lateRate = 0;
            double onlineRate = 0;
            if (late.equalsIgnoreCase("yes")) {
                lateRate = 0.05;
            }
            if (online.equalsIgnoreCase("yes")) {
                onlineRate = 0.02;
            }
            double surcharge = energy * lateRate;
            double rebate = energy * onlineRate;
            double total = energy + fixedCharge + energy * lateRate - energy * onlineRate;

            System.out.println(m + " " + u + " " + energy + " " + fixedCharge + " " + surcharge + " " + rebate + " " + total);
            yearTotal += total;
        }
        System.out.printf("Year total: ", yearTotal);
        System.out.println("\nCASTING EXAMPLES");

        int a = 7, b = 2;
        System.out.println("Wrong: 7 / 2 = " + (a / b));
        System.out.println("Correct: 7 / 2.0 = " + ((double) a / b));

        int big = Integer.MAX_VALUE;
        System.out.println("Overflow: MAX + 1 = " + (big + 1));
        long safe = (long) big + 1;
        System.out.println("Correct with long: " + safe);

        double bill = 450.75;
        int cut = (int) bill;
        System.out.println("Wrong: (int) 450.75 = " + cut);
        System.out.println("Correct: Math.round(450.75) = " + Math.round(bill));
    }
}