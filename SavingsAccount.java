import javax.swing.SwingUtilities;

/**
 * Main.java
 *
 * The entry point of the application. All it does is start the GUI on
 * Swing's "Event Dispatch Thread" (the standard, recommended way to start
 * any Swing application), then show the window.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                BankAccountFormGUI form = new BankAccountFormGUI();
                form.setVisible(true);
            }
        });
    }
}
