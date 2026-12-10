package lk.freshmart.app;

import lk.freshmart.ui.K2703185FreshMartFrame;
import javax.swing.SwingUtilities;

public class K2703185FreshMartApplication {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            K2703185FreshMartFrame frame =
                    new K2703185FreshMartFrame();

            frame.setVisible(true);
        });
    }
}
