/**
 * SavingsAccount.java
 *
 * Concrete (non-abstract) subclass of Account.
 * Rule from the coursework table: minimum deposit UGX 50,000.
 * Special rule: Earns interest, no overdraft.
 */
public class SavingsAccount extends Account {

    public SavingsAccount(String firstName, String lastName, String nin, String email,
                           String phoneNumber, String pin, int dobYear, int dobMonth, int dobDay,
                           String branch, double openingDeposit) {
        // super(...) just hands all the values up to the Account constructor.
        super(firstName, lastName, nin, email, phoneNumber, pin, dobYear, dobMonth, dobDay, branch, openingDeposit);
    }

    @Override
    public double minimumDeposit() {
        return 50000.0;
    }

    @Override
    public String getAccountTypeName() {
        return "Savings";
    }

    @Override
    public String getSpecialRule() {
        return "Earns interest, no overdraft";
    }
}
