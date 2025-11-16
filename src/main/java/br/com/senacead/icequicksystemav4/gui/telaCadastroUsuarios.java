package br.com.senacead.icequicksystemav4.gui;

import br.com.senacead.icequicksystemav4.persistencia.Usuario;
import br.com.senacead.icequicksystemav4.persistencia.UsuarioDao;
import javax.swing.JOptionPane;

public class telaCadastroUsuarios extends javax.swing.JFrame {

    /**
     * Tela responsável pelo cadastro e alteração de usuários do sistema.
     * Permite criar novos registros, alterar dados existentes, validar
     * duplicidade de login e aplicar criptografia de senha .
     */
    private final telaListaUsuarios parentLista;
    private Usuario usuarioEmEdicao;
    private boolean modoEdicao;

    public telaCadastroUsuarios() {
        this(null, null);
    }

    public telaCadastroUsuarios(Usuario usuario, telaListaUsuarios parentLista) {
        this.parentLista = parentLista;
        this.usuarioEmEdicao = usuario;
        this.modoEdicao = (usuario != null);
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parentLista);
        configurarModo();
        if (modoEdicao) {
            preencherCampos(usuarioEmEdicao);
        }
    }

    /**
     * Define o texto da tela e do botão de acordo com o modo atual
     * (cadastro/edição).
     */
    private void configurarModo() {
        if (modoEdicao) {
            jLabel2.setText("ALTERAR USUÁRIO");
            btnSalvarCadUsu.setText("SALVAR ALTERAÇÕES");
        } else {
            jLabel2.setText("CADASTRO USUÁRIOS");
            btnSalvarCadUsu.setText("CADASTRAR USUÁRIO");
        }
    }

    /**
     * Preenche os campos com os dados do usuário em edição.
     */
    private void preencherCampos(Usuario u) {
        txtNomeUsuario.setText(u.getNomeUsuario());
        txtSobrenomeUsuario.setText(u.getSobrenomeUsuario());
        txtLoginUsuario.setText(u.getLoginUsuario());
        txtSenhaUsuario.setText("");
        cmbCargoUsuario.setSelectedItem(u.getCargoUsuario());
    }

    /**
     * Salva um novo usuário ou atualiza um existente, realizando validações e
     * evitando duplicidade de login.
     */
    private void salvarOuAtualizarUsuario() {
        try {
            String nome = txtNomeUsuario.getText().trim();
            String sobrenome = txtSobrenomeUsuario.getText().trim();
            String login = txtLoginUsuario.getText().trim();
            String senhaDigitada = txtSenhaUsuario.getText().trim();
            String cargo = (String) cmbCargoUsuario.getSelectedItem();

            if (nome.isEmpty() || sobrenome.isEmpty() || login.isEmpty() || (!modoEdicao && senhaDigitada.isEmpty())) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos (senha obrigatória apenas no cadastro)!");
                return;
            }

            boolean loginDuplicado = modoEdicao
                    ? UsuarioDao.existePorLoginExcluindoId(login, usuarioEmEdicao.getIdUsuario())
                    : UsuarioDao.existePorLogin(login);

            if (loginDuplicado) {
                JOptionPane.showMessageDialog(this, "Já existe usuário com este login.");
                txtLoginUsuario.requestFocus();
                return;
            }

            if (!modoEdicao) {

                Usuario novo = new Usuario();
                novo.setNomeUsuario(nome);
                novo.setSobrenomeUsuario(sobrenome);
                novo.setLoginUsuario(login);
                novo.setSenhaUsuario(senhaDigitada);
                novo.setCargoUsuario(cargo);
                UsuarioDao.cadastrar(novo);
                JOptionPane.showMessageDialog(this, "✅ Usuário cadastrado com sucesso!");
            } else {

                usuarioEmEdicao.setNomeUsuario(nome);
                usuarioEmEdicao.setSobrenomeUsuario(sobrenome);
                usuarioEmEdicao.setLoginUsuario(login);
                usuarioEmEdicao.setCargoUsuario(cargo);

                if (!senhaDigitada.isBlank()) {
                    String novaHash = br.com.senacead.icequicksystemav4.util.Criptografia.getMD5(senhaDigitada);
                    usuarioEmEdicao.setSenhaUsuario(novaHash);
                }
                UsuarioDao.atualizar(usuarioEmEdicao);
                JOptionPane.showMessageDialog(this, "✅ Usuário atualizado com sucesso!");
            }

            if (parentLista != null) {
                parentLista.carregarTabelaUsuarios();
                parentLista.limparPesquisa();
            }
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnSalvarCadUsu = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNomeUsuario = new javax.swing.JTextField();
        txtLoginUsuario = new javax.swing.JTextField();
        btnCldCadUsu = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtSenhaUsuario = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtSobrenomeUsuario = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        cmbCargoUsuario = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de usuarios");

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));
        jPanel3.setPreferredSize(new java.awt.Dimension(720, 530));

        jLabel2.setFont(new java.awt.Font("HP Simplified", 1, 50)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 0, 102));
        jLabel2.setText("CADASTRO USUARIOS");

        btnSalvarCadUsu.setBackground(new java.awt.Color(255, 102, 102));
        btnSalvarCadUsu.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnSalvarCadUsu.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarCadUsu.setText("CADASTRAR USUARIO");
        btnSalvarCadUsu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarCadUsuActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("NOME:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("LOGIN:");

        btnCldCadUsu.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        btnCldCadUsu.setForeground(new java.awt.Color(255, 102, 102));
        btnCldCadUsu.setText("CANCELAR");
        btnCldCadUsu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCldCadUsuActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("SOBRENOME:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("SENHA:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("CARGO:");

        cmbCargoUsuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Gerente", "Financeiro", "Atendente", " " }));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnCldCadUsu, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(14, 14, 14)
                                .addComponent(txtNomeUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(73, 73, 73)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtSenhaUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtSobrenomeUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(37, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSalvarCadUsu)
                                .addGap(50, 50, 50))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtLoginUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbCargoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(124, 124, 124))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(jLabel2)
                .addGap(37, 37, 37)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNomeUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(txtSobrenomeUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(56, 56, 56)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLoginUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSenhaUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel5))
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(cmbCargoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(81, 81, 81)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCldCadUsu)
                    .addComponent(btnSalvarCadUsu))
                .addGap(35, 35, 35))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 750, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 /**
     * Botão SALVAR — executa o método principal de gravação.
     */
    private void btnSalvarCadUsuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarCadUsuActionPerformed
        salvarOuAtualizarUsuario();


    }//GEN-LAST:event_btnSalvarCadUsuActionPerformed
    /**
     * Botão CANCELAR — fecha a tela sem salvar.
     */
    private void btnCldCadUsuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCldCadUsuActionPerformed

        dispose();

    }//GEN-LAST:event_btnCldCadUsuActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCldCadUsu;
    private javax.swing.JButton btnSalvarCadUsu;
    private javax.swing.JComboBox<String> cmbCargoUsuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField txtLoginUsuario;
    private javax.swing.JTextField txtNomeUsuario;
    private javax.swing.JTextField txtSenhaUsuario;
    private javax.swing.JTextField txtSobrenomeUsuario;
    // End of variables declaration//GEN-END:variables
}
