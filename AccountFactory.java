/**
 * Account.java
 *
 * This is the ABSTRACT base class for every type of bank account in the
 * First Bank Uganda system. It is "abstract" because we never create a
 * plain Account by itself - we always create one of its concrete child
 * classes (SavingsAccount, CurrentAccount, FixedDepositAccount,
 * StudentAccount, JointAccount).
 *
 * The class stores all the fields that EVERY account type needs
 * (name, NIN, email, phone, PIN, date of birth, branch, deposit, account
 * number). Each child class then adds its own special rule by overriding
 * the abstract method minimumDeposit().
 *
 * This is the "polymorphism" the coursework asks for: the form code will
 * hold a variable of type Account, but depending on which subclass was
 * actually created, calling account.minimumDeposit() will automatically
 * run the correct version for that account type.
 */
public abstract class Account {

    // ---- Fields shared by every account type ----
    protected String accountNumber;   // e.g. KLA-2026-000142 (generated, not typed by the user)
    protected String firstName;
    protected String lastName;
    protected String nin;             // National ID Number (14 characters)
    protected String email;
    protected String phoneNumber;     // Format: +256XXXXXXXXX
    protected String pin;             // 4-6 digit PIN (stored as text for simplicity)
    protected int dobYear;
    protected int dobMonth;           // 1 = January ... 12 = December
    protected int dobDay;
    protected String branch;          // Kampala, Gulu, Mbarara, Jinja, Mbale
    protected double openingDeposit;

    /**
     * Simple constructor. We pass in everything the form collected.
     * The accountNumber is NOT set here - it is generated later, only
     * after the form confirms every field passed validation.
     */
    public Account(String firstName, String lastName, String nin, String email,
                    String phoneNumber, String pin, int dobYear, int dobMonth, int dobDay,
                    String branch, double openingDeposit) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.nin = nin;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.dobYear = dobYear;
        this.dobMonth = dobMonth;
        this.dobDay = dobDay;
        this.branch = branch;
        this.openingDeposit = openingDeposit;
    }

    // ---- ABSTRACT METHODS ----
    // Every child class MUST provide its own version of these two methods.
    // This is where the "Minimum Opening Deposit by Account Type" table
    // from the coursework becomes real code.

    /** @return the minimum opening deposit (in UGX) required for this account type. */
    public abstract double minimumDeposit();

    /** @return a friendly name for this account type, e.g. "Savings". */
    public abstract String getAccountTypeName();

    /** @return a short description of the special rule for this account type. */
    public abstract String getSpecialRule();

    // ---- Plain getters and setters (no advanced logic, just storage) ----

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getNin() { return nin; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPin() { return pin; }
    public int getDobYear() { return dobYear; }
    public int getDobMonth() { return dobMonth; }
    public int getDobDay() { return dobDay; }
    public String getBranch() { return branch; }
    public double getOpeningDeposit() { return openingDeposit; }

    /**
     * Builds the Date of Birth as a simple "YYYY-MM-DD" text string,
     * zero-padding the month and day so it always looks like 2004-02-29.
     */
    public String getDobAsText() {
        return String.format("%04d-%02d-%02d", dobYear, dobMonth, dobDay);
    }

    /**
     * Builds the exact "Account Summary" line shown in the coursework example:
     * ACC: KLA-2026-000142 | Okello Allan | Savings | Kampala | DOB 2004-02-29 |
     * +256772123456 | Deposit 50,000 | okello.allan@firstbank.co.ug
     */
    public String getFormattedSummary() {
        // We use a NumberFormat-style comma grouping for the deposit amount.
        String depositText = String.format("%,.0f", openingDeposit);

        return "ACC: " + accountNumber
                + " | " + firstName + " " + lastName
                + " | " + getAccountTypeName()
                + " | " + branch
                + " | DOB " + getDobAsText()
                + " | " + phoneNumber
                + " | Deposit " + depositText
                + " | " + email;
    }
}
