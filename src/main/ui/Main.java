package ui;

import javax.swing.SwingUtilities;

/**
 * This is the entry point for the Stock Portfolio app.
 * Initializes the app and start the command line ui.
 */

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(StockAppGUI::new);
//
//        StockApp app = new StockApp();
//        app.start();
    }
}
