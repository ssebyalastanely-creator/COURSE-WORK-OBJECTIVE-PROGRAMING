/**
 * CurrentAccount.java
 *
 * Concrete subclass of Account.
 * Rule from the coursework table: minimum deposit UGX 200,000.
 * Special rule: Overdraft allowed, no interest.
 */
public class CurrentAccount extends Account {

    public CurrentAccount(String firstName, String lastName, String nin, String email,
                           String phoneNumber, String pin, int dobYear, int dobMonth, int dobDay,
                           String branch, double openingDeposit) {
        super(firstName, lastName, nin, email, phoneNumber, pin, dobYear, dobMonth, dobDay, branch, openingDeposit);
    }

    @Override
    public double minimumDeposit() {
        return 200000.0;
    }

    @Override
    public String getAccountTypeName() {
        return "Current";
    }

    @Override
    public String getSpecialRule() {
        return "Overdraft allowed, no interest";
    }
}
