/**
 * AccountFactory.java
 *
 * A small helper class with one job: look at the Account Type the user
 * picked in the combo box (a plain String like "Savings" or "Joint") and
 * build the matching Account subclass object.
 *
 * This is the piece that makes the polymorphism in the coursework
 * actually happen. After this method runs, the rest of the program
 * (validation, the database, the summary text) only ever talks to the
 * variable through its parent type "Account" - but Java will still run
 * the correct overridden method (e.g. minimumDeposit()) for whichever
 * real subclass was created here.
 */
public class AccountFactory {

    /**
     * Creates the correct Account subclass for the given account type.
     *
     * @param accountType     one of: Savings, Current, Fixed Deposit, Student, Joint
     * @param secondHolderNin only used when accountType is "Joint"; pass null/"" otherwise
     */
    public static Account createAccount(String accountType,
                                         String firstName, String lastName, String nin,
                                         String email, String phoneNumber, String pin,
                                         int dobYear, int dobMonth, int dobDay,
                                         String branch, double openingDeposit,
                                         String secondHolderNin) {

        if (accountType.equals("Savings")) {
            return new SavingsAccount(firstName, lastName, nin, email, phoneNumber, pin,
                    dobYear, dobMonth, dobDay, branch, openingDeposit);

        } else if (accountType.equals("Current")) {
            return new CurrentAccount(firstName, lastName, nin, email, phoneNumber, pin,
                    dobYear, dobMonth, dobDay, branch, openingDeposit);

        } else if (accountType.equals("Fixed Deposit")) {
            return new FixedDepositAccount(firstName, lastName, nin, email, phoneNumber, pin,
                    dobYear, dobMonth, dobDay, branch, openingDeposit);

        } else if (accountType.equals("Student")) {
            return new StudentAccount(firstName, lastName, nin, email, phoneNumber, pin,
                    dobYear, dobMonth, dobDay, branch, openingDeposit);

        } else if (accountType.equals("Joint")) {
            return new JointAccount(firstName, lastName, nin, email, phoneNumber, pin,
                    dobYear, dobMonth, dobDay, branch, openingDeposit, secondHolderNin);

        } else {
            // This should never happen because the combo box only offers
            // the five valid options, but we guard against it anyway.
            throw new IllegalArgumentException("Unknown account type: " + accountType);
        }
    }
}
