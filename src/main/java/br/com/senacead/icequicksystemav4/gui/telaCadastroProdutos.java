package br.com.senacead.icequicksystemav4.gui;

import br.com.senacead.icequicksystemav4.persistencia.Produto;
import br.com.senacead.icequicksystemav4.persistencia.ProdutoDao;
import javax.swing.JOptionPane;

/**
 * Tela de cadastro e edição de produtos. Permite inserir novos produtos ou
 * atualizar dados existentes.
 */
public class telaCadastroProdutos extends javax.swing.JFrame {

    /**
     * Tela de listagem para atualizar após o cadastro/edição.
     */
    private final telaListaProdutos parentLista;
    private Produto produtoEmEdicao;
    private boolean modoEdicao;

    public telaCadastroProdutos(Produto produto, telaListaProdutos parentLista) {
        this.parentLista = parentLista;
        this.produtoEmEdicao = produto;
        this.modoEdicao = (produto != null);

        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        if (modoEdicao) {
            preencherCampos(produtoEmEdicao);
            jLabel2.setText("ALTERAR PRODUTO");
            btnSalvarCadProd.setText("SALVAR ALTERAÇÕES");
        } else {
            jLabel2.setText("CADASTRO PRODUTOS");
            btnSalvarCadProd.setText("CADASTRAR PRODUTO");
        }
    }

    /**
     * Preenche os campos com os dados do produto em edição.
     */
    private void preencherCampos(Produto p) {
        txtNomeProduto.setText(p.getNomeProduto());
        txtPreco.setText(String.valueOf(p.getPrecoProduto()).replace('.', ','));
    }

    /**
     * Salva um novo produto ou atualiza um existente, validando os campos e
     * evitando duplicidade de nomes.
     */
    private void salvarOuAtualizarProduto() {
        try {
            String nome = txtNomeProduto.getText().trim();
            String precoStr = txtPreco.getText().trim();

            if (nome.isEmpty() || precoStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
                return;
            }

            double preco;
            try {
                preco = Double.parseDouble(precoStr.replace(',', '.'));
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Preço inválido. Use apenas números (ex.: 10,50).");
                return;
            }

            boolean nomeDuplicado = modoEdicao
                    ? ProdutoDao.existePorNomeExcluindoId(nome, produtoEmEdicao.getIdProduto())
                    : ProdutoDao.existePorNome(nome);

            if (nomeDuplicado) {
                JOptionPane.showMessageDialog(this, "Já existe um produto com este nome.");
                txtNomeProduto.requestFocus();
                return;
            }

            if (!modoEdicao) {

                Produto novo = new Produto();
                novo.setNomeProduto(nome);
                novo.setPrecoProduto(preco);
                ProdutoDao.cadastrar(novo);
                JOptionPane.showMessageDialog(this, "✅ Produto cadastrado com sucesso!");
            } else {

                produtoEmEdicao.setNomeProduto(nome);
                produtoEmEdicao.setPrecoProduto(preco);
                ProdutoDao.atualizar(produtoEmEdicao);
                JOptionPane.showMessageDialog(this, "✅ Produto atualizado com sucesso!");
            }

            if (parentLista != null) {
                parentLista.carregarTabelaProdutos();
                parentLista.limparPesquisa();
            }
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar produto: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnSalvarCadProd = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNomeProduto = new javax.swing.JTextField();
        txtPreco = new javax.swing.JTextField();
        btnCldCadPro = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cadastro de produtos");

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));
        jPanel3.setPreferredSize(new java.awt.Dimension(720, 530));

        jLabel2.setFont(new java.awt.Font("HP Simplified", 1, 50)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 0, 102));
        jLabel2.setText("CADASTRO PRODUTOS");

        btnSalvarCadProd.setBackground(new java.awt.Color(255, 102, 102));
        btnSalvarCadProd.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnSalvarCadProd.setForeground(new java.awt.Color(255, 255, 255));
        btnSalvarCadProd.setText("CADASTRAR PRODUTO");
        btnSalvarCadProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarCadProdActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("NOME:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("PREÇO : ");

        btnCldCadPro.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        btnCldCadPro.setForeground(new java.awt.Color(255, 102, 102));
        btnCldCadPro.setText("CANCELAR");
        btnCldCadPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCldCadProActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3))
                        .addGap(24, 24, 24)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(txtNomeProduto)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnCldCadPro, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(114, 114, 114)
                        .addComponent(btnSalvarCadProd)))
                .addGap(88, 88, 88))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(120, 120, 120)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(jLabel2)
                .addGap(62, 62, 62)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNomeProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtPreco, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvarCadProd)
                    .addComponent(btnCldCadPro))
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    /**
     * Chama o método salvarOuAtualizarProduto.
     */
    private void btnSalvarCadProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarCadProdActionPerformed
        salvarOuAtualizarProduto();
    }//GEN-LAST:event_btnSalvarCadProdActionPerformed
    /**
     * Fecha a tela sem salvar alterações.
     */
    private void btnCldCadProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCldCadProActionPerformed

        dispose();
    }//GEN-LAST:event_btnCldCadProActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCldCadPro;
    private javax.swing.JButton btnSalvarCadProd;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTextField txtNomeProduto;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables
}
