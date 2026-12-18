
package empresadecorar;

import GUI.Splashcreen;
import GUI.LoginE;
import GUI.PrincipalE;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class EmpresaDecorar {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Splashcreen splash = new Splashcreen(new javax.swing.JFrame(), false);
            splash.setVisible(true);

            // Timer de 3 segundos para q la imagen dura 3 segundos ante login
            new Timer(1000, e -> {
                splash.dispose();
                new LoginE(new javax.swing.JFrame(), false).setVisible(true);
                ((Timer)e.getSource()).stop();
            }).start();
        });
        
        
    }
}

