// This is the main parent class for all applicants
public abstract class Applicant {
    // Basic information
    private String firstName;
    private String lastName;
    private String socialInsuranceNumber;

    // Constructor
    public Applicant(String firstName, String lastName, String socialInsuranceNumber) {
        // check if fields are not empty
        if(firstName.isEmpty() || lastName.isEmpty() || socialInsuranceNumber.isEmpty()) {
            System.out.println("Fields cannot be empty.");
        }
        this.firstName = firstName;
        this.lastName = lastName;
        this.socialInsuranceNumber = socialInsuranceNumber;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSocialNumber() {
        return socialInsuranceNumber;
    }

    // Abstract method for earnings
    public abstract double earnings();

    // To print applicant info
    public String toString() {
        return "Name: " + firstName + " " + lastName + "\nSIN: " + socialInsuranceNumber;
    }
}
