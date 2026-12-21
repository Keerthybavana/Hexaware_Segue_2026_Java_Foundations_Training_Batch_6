import java.util.Scanner;
public class LoanEngine{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int approve=0;
        int dailylimit=3;
        for(int i=1;i<=10;i++) {
            System.out.println("APPLICATION" + i + "--");
            System.out.print("Age: ");
            int age = sc.nextInt();
            System.out.print("Montly Income: ");
            double salary = sc.nextDouble();
            System.out.print("Current EMI: ");
            double emi = sc.nextDouble();
            System.out.print("Current score: ");
            int score = sc.nextInt();
            System.out.print("Job Type(salary/business/none): ");
            String job = sc.next();
            System.out.print("Existings Loan: ");
            int loans = sc.nextInt();

            if (age < 0 || salary < 0 || emi < 0 || score < 500 || score > 1000 || loans < 0) {
                System.out.println("Invalid record");
                continue;
            }
            String result = "Rejected";
            String reason;

            if (age < 21 || age > 60) {
                reason = "Age must be 21 to 60";
            } else if (salary == 0) {
                reason = "No income";
            } else if (emi > salary * 0.5) {
                reason = "EMI is more than half of income";
            } else if (score < 650) {
                reason = "Credit score is low";
            } else if (job.equalsIgnoreCase("none")) {
                reason = "Not employed";
            } else {
                if (loans >= 3) {
                    reason = "Too many existing loans";
                } else {
                    result = "Approved";
                    reason = "All conditions met";
                }
            }
            System.out.println("Decision: " + result);
            System.out.println("Score: " + score);
            System.out.println("Reason: " + reason);
            if (result.equals("Approved")) {
                String band;
                if (score >= 800) {
                    band = "High";
                } else if (score >= 700) {
                    band = "Medium";
                } else {
                    band = "Average";
                }
                String offer = switch (band) {
                    case "High" -> "Gold Loan Plan at 8.5%";
                    case "Medium" -> "Silver Loan Plan at 10%";
                    default -> "Basic Loan Plan at 12%";
                };
                System.out.println("Offer: " + offer);
                approve++;
            }

            if (approve == dailylimit) {
                System.out.println("\nDaily approval limit reached");
                break;
            }
        }
        System.out.println("Total approved: " + approve);
        sc.close();

    }
}