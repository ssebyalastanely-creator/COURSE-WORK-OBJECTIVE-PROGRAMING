/**
 * FixedDepositAccount.java
 *
 * Concrete subclass of Account.
 * Rule from the coursework table: minimum deposit UGX 1,000,000.
 * Special rule: Locked term, highest interest.
 */
public class FixedDepositAccount extends Account {

    public FixedDepositAccount(String firstName, String lastName, String nin, String email,
                                String phoneNumber, String pin, int dobYear, int dobMonth, int dobDay,
                                String branch, double openingDeposit) {
        super(firstName, lastName, nin, email, phoneNumber, pin, dobYear, dobMonth, dobDay, branch, openingDeposit);
    }

    @Override
    public double minimumDeposit() {
        return 1000000.0;
    }

    @Override
    public String getAccountTypeName() {
        return "Fixed Deposit";
    }

    @Override
    public String getSpecialRule() {
        return "Locked term, highest interest";
    }
}
