import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Year;
import java.util.Properties;

/**
 * AccountNumberGenerator.java
 *
 * Builds account numbers in the format required by the coursework:
 *      BRANCHCODE-YYYY-xxxxxx
 * e.g. KLA-2026-000142
 *
 * The counter is "per-year, per-branch", meaning Kampala and Gulu each
 * keep their own separate count, and the count restarts at the start of
 * a new year. To make the counter survive between runs of the program
 * (so account numbers keep incrementing instead of resetting every time
 * you start the app), the counts are saved in a small text file called
 * "account_counters.properties" sitting next to the program.
 */
public class AccountNumberGenerator {

    private static final String COUNTER_FILE = "account_counters.properties";

    /**
     * Converts a full branch name (as shown in the combo box) into its
     * three-letter branch code used inside the account number.
     */
    public static String branchCodeFor(String branchName) {
        switch (branchName) {
            case "Kampala": return "KLA";
            case "Gulu":    return "GUL";
            case "Mbarara": return "MBR";
            case "Jinja":   return "JIN";
            case "Mbale":   return "MBL";
            default:        return "UNK"; // should not happen - combo box limits choices
        }
    }

    /**
     * Generates the next account number for the given branch, for the
     * current calendar year, and saves the updated counter back to disk.
     */
    public static synchronized String generateNextAccountNumber(String branchName) {
        String branchCode = branchCodeFor(branchName);
        int currentYear = Year.now().getValue();
        String counterKey = branchCode + "_" + currentYear;

        Properties counters = loadCounters();

        int nextSequence = 1;
        String existingValue = counters.getProperty(counterKey);
        if (existingValue != null) {
            try {
                nextSequence = Integer.parseInt(existingValue) + 1;
            } catch (NumberFormatException e) {
                nextSequence = 1; // if the file got corrupted somehow, just start over safely
            }
        }

        counters.setProperty(counterKey, String.valueOf(nextSequence));
        saveCounters(counters);

        // Format the running number as 6 digits, padded with leading zeros (e.g. 000142).
        String paddedSequence = String.format("%06d", nextSequence);

        return branchCode + "-" + currentYear + "-" + paddedSequence;
    }

    /** Reads the counters file from disk. Returns an empty Properties object if it does not exist yet. */
    private static Properties loadCounters() {
        Properties props = new Properties();
        File file = new File(COUNTER_FILE);
        if (file.exists()) {
            try (FileInputStream in = new FileInputStream(file)) {
                props.load(in);
            } catch (IOException e) {
                System.out.println("Warning: could not read " + COUNTER_FILE + " (" + e.getMessage() + ")");
            }
        }
        return props;
    }

    /** Writes the counters back to disk so the next run of the program remembers them. */
    private static void saveCounters(Properties props) {
        try (FileOutputStream out = new FileOutputStream(COUNTER_FILE)) {
            props.store(out, "First Bank Uganda - per-branch, per-year account number counters");
        } catch (IOException e) {
            System.out.println("Warning: could not save " + COUNTER_FILE + " (" + e.getMessage() + ")");
        }
    }
}
