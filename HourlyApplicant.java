// This class is for hourly paid applicants
public class HourlyApplicant extends Applicant {
    private double wage;
    private double hours;

    // Constructor
    public HourlyApplicant(String firstName, String lastName, String socialInsuranceNumber, double wage, double hours) {
        super(firstName, lastName, socialInsuranceNumber);
        this.wage = wage;
        this.hours = hours;
    }

    // Get and set wage
    public double getWage() {
        return wage;
    }

    public void setWage(double wage) {
        this.wage = wage;
    }

    // Get and set hours
    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    // Earnings method
    public double earnings() {
        // if more than 40 hours, extra pay
        if (hours > 40) {
            return (40 * wage) + (hours - 40) * wage * 1.5;
        } else {
            return wage * hours;
        }
    }

    // To show details
    public String toString() {
        return super.toString() + "\nType: Hourly Applicant\nWage: $" + wage + "\nHours: " + hours + "\nEarnings: $" + earnings();
    }
}
