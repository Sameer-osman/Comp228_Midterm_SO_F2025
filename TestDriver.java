// This is the driver class to run the program
public class TestDriver {
    public static void main(String[] args) {

        // Hourly applicants
        HourlyApplicant h1 = new HourlyApplicant("Semir", "Osman", "146456789", 25, 40);
        HourlyApplicant h2 = new HourlyApplicant("Sara", "Omar", "997654921", 20, 45);
        HourlyApplicant h3 = new HourlyApplicant("Ali", "Jackson", "950636757", 22, 38);

        // Commission applicants
        CommissionApplicant c1 = new CommissionApplicant("Adam", "Khan", "781272393", 5000, 0.10);
        CommissionApplicant c2 = new CommissionApplicant("Steve", "Smith", "187454016", 8000, 0.12);
        CommissionApplicant c3 = new CommissionApplicant("Michael", "Oliver", "731540954", 7000, 0.15);

        // Print all details
        System.out.println(h1);
        System.out.println("Next Applicant:");
        System.out.println(h2);
        
        System.out.println("Next Applicant:");
        System.out.println(h3);
        
        System.out.println("Next Applicant:");
        System.out.println(c1);
        
        System.out.println("Next Applicant:");
        System.out.println(c2);
        
        System.out.println("Next Applicant:");
        System.out.println(c3);
    }
}
