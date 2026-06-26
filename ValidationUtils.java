/**
 * StudentAccount.java
 *
 * Concrete subclass of Account.
 * Rule from the coursework table: minimum deposit UGX 10,000.
 * Special rule: Applicant age must be 18-25 (this extra age check is
 * enforced separately in ValidationUtils, because it depends on the
 * date of birth, not just the account type).
 */
public class StudentAccount extends Account {

    public StudentAccount(String firstName, String lastName, String nin, String email,
                           String phoneNumber, String pin, int dobYear, int dobMonth, int dobDay,
                           String branch, double openingDeposit) {
        super(firstName, lastName, nin, email, phoneNumber, pin, dobYear, dobMonth, dobDay, branch, openingDeposit);
    }

    @Override
    public double minimumDeposit() {
        return 10000.0;
    }

    @Override
    public String getAccountTypeName() {
        return "Student";
    }

    @Override
    public String getSpecialRule() {
        return "Applicant age must be 18-25";
    }
}
