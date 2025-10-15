// This class is for commission based applicants
public class CommissionApplicant extends Applicant {
    private double grossSales;
    private double commissionRate;

    // Constructor
    public CommissionApplicant(String firstName, String lastName, String socialInsuranceNumber, double grossSales, double commissionRate) {
        super(firstName, lastName, socialInsuranceNumber);
        this.grossSales = grossSales;
        this.commissionRate = commissionRate;
    }

    // Get and set gross sales
    public double getGrossSales() {
        return grossSales;
    }

    public void setGrossSales(double grossSales) {
        this.grossSales = grossSales;
    }

    // Get and set commission rate
    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }

    // Earnings method
    public double earnings() {
        return grossSales * commissionRate;
    }
    

    // To show details
    public String toString() {
        return super.toString() + "\nType: Commission Applicant\nGross Sales: $" + grossSales + "\nCommission Rate: " + commissionRate + "\nEarnings: $" + earnings();
    }
}
