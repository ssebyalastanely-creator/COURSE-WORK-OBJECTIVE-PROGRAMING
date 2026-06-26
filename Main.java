/**
 * JointAccount.java
 *
 * Concrete subclass of Account.
 * Rule from the coursework table: minimum deposit UGX 100,000.
 * Special rule: Requires a second NIN.
 *
 * This class is slightly different from the other four because it needs
 * ONE EXTRA piece of data that plain Account does not have: the National
 * ID Number of the second person who will jointly own the account. We add
 * that as its own field, with its own getter, right here in the subclass.
 * This is a normal part of inheritance - a child class can add extra
 * fields/behaviour on top of whatever the parent class already gives it.
 */
public class JointAccount extends Account {

    private String secondHolderNin; // NIN of the second joint account holder

    public JointAccount(String firstName, String lastName, String nin, String email,
                         String phoneNumber, String pin, int dobYear, int dobMonth, int dobDay,
                         String branch, double openingDeposit, String secondHolderNin) {
        super(firstName, lastName, nin, email, phoneNumber, pin, dobYear, dobMonth, dobDay, branch, openingDeposit);
        this.secondHolderNin = secondHolderNin;
    }

    public String getSecondHolderNin() {
        return secondHolderNin;
    }

    @Override
    public double minimumDeposit() {
        return 100000.0;
    }

    @Override
    public String getAccountTypeName() {
        return "Joint";
    }

    @Override
    public String getSpecialRule() {
        return "Requires a second NIN";
    }
}
