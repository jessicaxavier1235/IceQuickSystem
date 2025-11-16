package br.com.senacead.icequicksystemav4.gui;

import br.com.senacead.icequicksystemav4.persistencia.Usuario;
import javax.swing.JOptionPane;

/**
 * Tela principal do sistema IceQuickSystemV4. Exibe o menu inicial e controla o
 * acesso às demais telas com base no cargo do Usuario} logado (Gerente,
 * Atendente ou Financeiro).
 */
public class telaMenu extends javax.swing.JFrame {

    private final Usuario usuarioLogado;

    public telaMenu(Usuario usuario) {
        initComponents();
        this.usuarioLogado = usuario;
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        aplicarPermissao(usuario.getCargoUsuario()); // Chama método para definir os acessos
    }

    /**
     * Recebe o tipo/cargo do usuário e ajusta o que ele pode acessar.
     */
    public void aplicarPermissao(String cargo) {
        String c = cargo == null ? "" : cargo.trim();

        switch (c) {
            case "Gerente":
                // Acesso total
                btnPedidos.setEnabled(true);
                btnRelVen.setEnabled(true);
                btnLisPro.setEnabled(true);
                btnLisUsu.setEnabled(true);
                break;

            case "Financeiro":
                // Pode apenas ver relatórios
                btnPedidos.setEnabled(false);
                btnRelVen.setEnabled(true);
                btnLisPro.setEnabled(false);
                btnLisUsu.setEnabled(false);
                break;

            case "Atendente":
                // Pode apenas abrir pedidos
                btnPedidos.setEnabled(true);
                btnRelVen.setEnabled(false);
                btnLisPro.setEnabled(false);
                btnLisUsu.setEnabled(false);
                break;

            default:
                // Nenhum acesso (caso o cargo esteja incorreto)
                btnPedidos.setEnabled(false);
                btnRelVen.setEnabled(false);

                btnLisPro.setEnabled(false);
                btnLisUsu.setEnabled(false);
                break;
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnPedidos = new javax.swing.JButton();
        btnLisPro = new javax.swing.JButton();
        btnLisUsu = new javax.swing.JButton();
        btnRelVen = new javax.swing.JButton();
        btnDeslogar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Menu principal");

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));

        jLabel2.setFont(new java.awt.Font("HP Simplified", 1, 50)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 0, 102));
        jLabel2.setText("MENU ");

        btnPedidos.setBackground(new java.awt.Color(255, 102, 102));
        btnPedidos.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnPedidos.setForeground(new java.awt.Color(255, 255, 255));
        btnPedidos.setText("PEDIDOS");
        btnPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPedidosActionPerformed(evt);
            }
        });

        btnLisPro.setBackground(new java.awt.Color(255, 102, 102));
        btnLisPro.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnLisPro.setForeground(new java.awt.Color(255, 255, 255));
        btnLisPro.setText("PRODUTOS");
        btnLisPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLisProActionPerformed(evt);
            }
        });

        btnLisUsu.setBackground(new java.awt.Color(255, 102, 102));
        btnLisUsu.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnLisUsu.setForeground(new java.awt.Color(255, 255, 255));
        btnLisUsu.setText("USUARIOS");
        btnLisUsu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLisUsuActionPerformed(evt);
            }
        });

        btnRelVen.setBackground(new java.awt.Color(255, 102, 102));
        btnRelVen.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnRelVen.setForeground(new java.awt.Color(255, 255, 255));
        btnRelVen.setText("RELATORIO DO DIA");
        btnRelVen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRelVenActionPerformed(evt);
            }
        });

        btnDeslogar.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        btnDeslogar.setForeground(new java.awt.Color(255, 102, 102));
        btnDeslogar.setText("DESLOGAR");
        btnDeslogar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeslogarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(172, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnLisPro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPedidos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnLisUsu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnRelVen, javax.swing.GroupLayout.DEFAULT_SIZE, 322, Short.MAX_VALUE)
                            .addComponent(btnDeslogar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(155, 155, 155))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(249, 249, 249))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel2)
                .addGap(27, 27, 27)
                .addComponent(btnPedidos)
                .addGap(36, 36, 36)
                .addComponent(btnLisUsu)
                .addGap(38, 38, 38)
                .addComponent(btnLisPro)
                .addGap(40, 40, 40)
                .addComponent(btnRelVen)
                .addGap(42, 42, 42)
                .addComponent(btnDeslogar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 /**
     * Abre a tela de pedidos, passando o {@link Usuario} logado.
     */
    private void btnPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPedidosActionPerformed
        telaPedidos p = new telaPedidos(this, usuarioLogado);
        p.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnPedidosActionPerformed
    /**
     * Abre a tela de listagem de produtos.
     */
    private void btnLisProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLisProActionPerformed
        telaListaProdutos lp = new telaListaProdutos(this);
        lp.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnLisProActionPerformed
    /**
     * Abre a tela de listagem de usuários.
     */
    private void btnLisUsuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLisUsuActionPerformed
        telaListaUsuarios lu = new telaListaUsuarios(this);
        lu.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnLisUsuActionPerformed
    /**
     * Abre a tela de relatório de vendas do dia.
     */
    private void btnRelVenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRelVenActionPerformed
        telaRelatorioDia rd = new telaRelatorioDia(this);
        rd.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_btnRelVenActionPerformed
    /**
     * Desloga o usuário atual e retorna para a tela de login.
     */
    private void btnDeslogarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeslogarActionPerformed
        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente sair?",
                "Confirmação",
                JOptionPane.YES_NO_OPTION
        );

        if (resposta == JOptionPane.YES_OPTION) {
            dispose();
            telaLogin login = new telaLogin();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
        }
    }//GEN-LAST:event_btnDeslogarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDeslogar;
    private javax.swing.JButton btnLisPro;
    private javax.swing.JButton btnLisUsu;
    private javax.swing.JButton btnPedidos;
    private javax.swing.JButton btnRelVen;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
