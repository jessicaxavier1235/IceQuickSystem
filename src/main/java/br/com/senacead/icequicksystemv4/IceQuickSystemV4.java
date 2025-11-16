package br.com.senacead.icequicksystemv4;

import br.com.senacead.icequicksystemav4.gui.telaLogin;
import javax.swing.UIManager;

/**
 * Classe principal do sistema IceQuickSystemV4. Responsável por inicializar a
 * aplicação eabrir a tela de login.
 */
public class IceQuickSystemV4 {

    public static void main(String[] args) {
        try {
            // Personaliza os botões padrão dos JOptionPane
            UIManager.put("OptionPane.okButtonText", "OK");
            UIManager.put("OptionPane.yesButtonText", "Sim");
            UIManager.put("OptionPane.noButtonText", "Não");
            UIManager.put("OptionPane.cancelButtonText", "Cancelar");

            // Abre a tela de login
            java.awt.EventQueue.invokeLater(() -> {
                new telaLogin().setVisible(true);
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
