package br.com.senacead.icequicksystemav4.gui;

import br.com.senacead.icequicksystemav4.persistencia.Usuario;
import br.com.senacead.icequicksystemav4.persistencia.UsuarioDao;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 * Tela de listagem de usuários cadastrados no sistema. Permite pesquisar,
 * criar, alterar e excluir registros de usuários
 */
public class telaListaUsuarios extends javax.swing.JFrame {

    private final telaMenu parent;

    public telaListaUsuarios() {
        this(null);
    }

    public telaListaUsuarios(telaMenu parent) {
        this.parent = parent;
        initComponents();
        tblUsuarios.setDefaultEditor(Object.class, null);
        tblUsuarios.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        carregarTabelaUsuarios();
        configurarPesquisaAutomatica();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
    }

    /**
     * Carrega usuários do banco e exibe na tabela.
     */
    public void carregarTabelaUsuarios() {
        DefaultTableModel model = (DefaultTableModel) tblUsuarios.getModel();
        model.setRowCount(0);

        boolean incluirInativos = cBoxInativo.isSelected();
        List<Usuario> usuarios = UsuarioDao.listarTodos(incluirInativos);

        for (Usuario u : usuarios) {
            model.addRow(new Object[]{
                u.getNomeUsuario(),
                u.getSobrenomeUsuario(),
                u.getLoginUsuario(),
                u.getCargoUsuario(),
                u.isAtivo() ? "Sim" : "Não"
            });
        }
    }

    /**
     * Limpa o campo de pesquisa e recarrega a lista completa.
     */
    public void limparPesquisa() {
        txtPesquisaUsuario.setText("");
    }

    /**
     * Configura a pesquisa automática conforme texto digitado.
     */
    private void configurarPesquisaAutomatica() {
        txtPesquisaUsuario.getDocument().addDocumentListener(new DocumentListener() {
            private void aplicarFiltro() {
                String filtro = txtPesquisaUsuario.getText();
                if (filtro == null || filtro.isBlank()) {
                    carregarTabelaUsuarios();
                } else {
                    filtrarTabela(filtro.trim());
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                aplicarFiltro();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                aplicarFiltro();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                aplicarFiltro();
            }
        });
    }

    /**
     * Filtra usuários pelo nome informado.
     */
    private void filtrarTabela(String filtroNome) {
        DefaultTableModel model = (DefaultTableModel) tblUsuarios.getModel();
        model.setRowCount(0);

        List<Usuario> usuarios = UsuarioDao.listarPorNome(filtroNome);
        for (Usuario u : usuarios) {
            model.addRow(new Object[]{
                u.getNomeUsuario(),
                u.getSobrenomeUsuario(),
                u.getLoginUsuario(),
                u.getCargoUsuario(),
                u.isAtivo() ? "Sim" : "Não"
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();
        lblMensagem = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblUsuarios = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnnNovoCadUsuario = new javax.swing.JButton();
        btnAlterarCadUsuario = new javax.swing.JButton();
        btnExcluirCadUsuario = new javax.swing.JButton();
        txtPesquisaUsuario = new javax.swing.JTextField();
        cBoxInativo = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Lista de usuarios");

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));
        jPanel3.setPreferredSize(new java.awt.Dimension(800, 1000));

        jLabel2.setFont(new java.awt.Font("HP Simplified", 1, 50)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 0, 102));
        jLabel2.setText("LISTA USUARIOS");

        btnMenu.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(255, 102, 102));
        btnMenu.setText("MENU");
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        tblUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nome ", "Sobrenome", "Login", "Cargo", "Ativo?"
            }
        ));
        jScrollPane1.setViewportView(tblUsuarios);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Pesquisa usuario por nome:");

        btnnNovoCadUsuario.setBackground(new java.awt.Color(255, 102, 102));
        btnnNovoCadUsuario.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnnNovoCadUsuario.setForeground(new java.awt.Color(255, 255, 255));
        btnnNovoCadUsuario.setText("CADASTRAR NOVO");
        btnnNovoCadUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnnNovoCadUsuarioActionPerformed(evt);
            }
        });

        btnAlterarCadUsuario.setBackground(new java.awt.Color(255, 102, 102));
        btnAlterarCadUsuario.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnAlterarCadUsuario.setForeground(new java.awt.Color(255, 255, 255));
        btnAlterarCadUsuario.setText("ALTERAR ");
        btnAlterarCadUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarCadUsuarioActionPerformed(evt);
            }
        });

        btnExcluirCadUsuario.setBackground(new java.awt.Color(255, 102, 102));
        btnExcluirCadUsuario.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnExcluirCadUsuario.setForeground(new java.awt.Color(255, 255, 255));
        btnExcluirCadUsuario.setText("DESATIVAR");
        btnExcluirCadUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirCadUsuarioActionPerformed(evt);
            }
        });

        cBoxInativo.setText("Mostrar usuario(s) inativo(s)");
        cBoxInativo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cBoxInativoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(btnAlterarCadUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(28, 28, 28)
                                .addComponent(txtPesquisaUsuario))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 477, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(46, 46, 46)
                                        .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(24, 24, 24)
                                        .addComponent(btnExcluirCadUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(24, 24, 24)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(btnnNovoCadUsuario)
                                            .addComponent(cBoxInativo, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblMensagem)
                .addGap(0, 787, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(227, 227, 227))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(161, 161, 161)
                                .addComponent(lblMensagem))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(jLabel2)
                                .addGap(28, 28, 28)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel1)
                                    .addComponent(txtPesquisaUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(15, 15, 15)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 786, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(198, 198, 198)
                        .addComponent(cBoxInativo)
                        .addGap(64, 64, 64)
                        .addComponent(btnnNovoCadUsuario)
                        .addGap(35, 35, 35)
                        .addComponent(btnAlterarCadUsuario)
                        .addGap(31, 31, 31)
                        .addComponent(btnExcluirCadUsuario)
                        .addGap(35, 35, 35)
                        .addComponent(btnMenu)))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 806, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
/**
     * Retorna ao menu principal.
     */
    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        if (parent != null) {
            parent.setVisible(true);
            parent.toFront();
        }
        dispose();

    }//GEN-LAST:event_btnMenuActionPerformed
    /**
     * Abre tela de cadastro de novo usuário.
     */
    private void btnnNovoCadUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnNovoCadUsuarioActionPerformed
        new telaCadastroUsuarios(null, this).setVisible(true);
    }//GEN-LAST:event_btnnNovoCadUsuarioActionPerformed
    /**
     * Abre tela para alterar usuário selecionado.
     */
    private void btnAlterarCadUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarCadUsuarioActionPerformed
        int row = tblUsuarios.getSelectedRow();
        if (row >= 0) {
            String login = tblUsuarios.getValueAt(row, 2).toString();
            Usuario u = UsuarioDao.buscarPorLogin(login);
            if (u != null) {
                new telaCadastroUsuarios(u, this).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Usuário não encontrado no banco de dados.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para alterar.");
        }


    }//GEN-LAST:event_btnAlterarCadUsuarioActionPerformed
    /**
     * Exclui o usuário selecionado após confirmação.
     */
    private void btnExcluirCadUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirCadUsuarioActionPerformed
        int row = tblUsuarios.getSelectedRow();
        if (row >= 0) {
            String login = tblUsuarios.getValueAt(row, 2).toString();
            int resposta = JOptionPane.showConfirmDialog(this,
                    "Deseja realmente desativar o usuário \"" + login + "\"?",
                    "Confirmação", JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {
                UsuarioDao.desativarPorLogin(login);
                JOptionPane.showMessageDialog(this, "Usuário desativado com sucesso!");
                carregarTabelaUsuarios();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para desativar.");
        }
    }//GEN-LAST:event_btnExcluirCadUsuarioActionPerformed

    private void cBoxInativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cBoxInativoActionPerformed
        carregarTabelaUsuarios();
    }//GEN-LAST:event_cBoxInativoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterarCadUsuario;
    private javax.swing.JButton btnExcluirCadUsuario;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnnNovoCadUsuario;
    private javax.swing.JCheckBox cBoxInativo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblMensagem;
    private javax.swing.JTable tblUsuarios;
    private javax.swing.JTextField txtPesquisaUsuario;
    // End of variables declaration//GEN-END:variables
}
