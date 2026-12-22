
import java.util.*;

public class InsurancePremiumBrand {
    static class Applicant {
        int age;
        double weight, height;
        boolean smoker;
        int term;
    }
    public static void main(String[] args) {
        Applicant a1 = new Applicant();
        a1.age = 22; a1.weight = 60; a1.height = 1.65; a1.smoker = false; a1.term = 10;
        Applicant a2 = new Applicant();
        a2.age = 30; a2.weight = 70; a2.height = 1.70; a2.smoker = true; a2.term = 15;
        Applicant a3 = new Applicant();
        a3.age = 40; a3.weight = 80; a3.height = 1.75; a3.smoker = false; a3.term = 10;
        Applicant a4 = new Applicant();
        a4.age = 50; a4.weight = 90; a4.height = 1.80; a4.smoker = true; a4.term = 20;
        Applicant a5 = new Applicant();
        a5.age = 25; a5.weight = 55; a5.height = 1.60; a5.smoker = false; a5.term = 15;
        Applicant a6 = new Applicant();
        a6.age = 35; a6.weight = 75; a6.height = 1.72; a6.smoker = false; a6.term = 10;
        Applicant a7 = new Applicant();
        a7.age = 60; a7.weight = 85; a7.height = 1.70; a7.smoker = true; a7.term = 15;
        Applicant a8 = new Applicant();
        a8.age = 17; a8.weight = 65; a8.height = 1.65; a8.smoker = false; a8.term = 10;
        List<Applicant> applicants = List.of(a1,a2,a3,a4,a5,a6,a7,a8);
        validation:
        for (Applicant a : applicants) {
            if (a.age < 18 || a.age > 65) {
                System.out.println("Ineligible Applicant!");
                break validation;
            }
            double bmi = a.weight / (a.height * a.height);
            String category;
            double loading;
            if (bmi < 18.5) {
                category = "Underweight";
                loading = 5;
            } else if (bmi < 25) {
                category = "Normal";
                loading = 0;
            } else if (bmi < 30) {
                category = "Overweight";
                loading = 10;
            } else {
                category = "Obese";
                loading = 20;
            }

            if (a.smoker) {
                loading += 15;
            }
            double basePremium = switch (a.age / 10) {
                case 2 -> a.term <= 10 ? 5000 : 7000;
                case 3, 4 -> a.term <= 10 ? 7000 : 9000;
                case 5, 6 -> a.term <= 10 ? 10000 : 12000;
                default -> 12000;
            };
            double finalPremium = basePremium + (basePremium * loading / 100);
            System.out.println("Age: " + a.age);
            System.out.println("BMI: " + bmi);
            System.out.println("Category: " + category);
            System.out.println("Loading: " + loading + "%");
            System.out.println("Base Premium: " + basePremium);
            System.out.println("Final Premium: " + finalPremium);
        }
    }
}
