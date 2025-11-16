package br.com.senacead.icequicksystemav4.gui;

import br.com.senacead.icequicksystemav4.persistencia.Produto;
import br.com.senacead.icequicksystemav4.persistencia.ProdutoDao;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 * Tela responsável por exibir a lista de produtos cadastrados no sistema.
 * Permite realizar operações de CRUD (criar, alterar, excluir) sobre os
 * produtos e aplicar filtros de pesquisa em tempo real.
 */
public class telaListaProdutos extends javax.swing.JFrame {

    /**
     * Referência ao menu principal, para retorno após o fechamento.
     */
    private final telaMenu parent;

    public telaListaProdutos() {
        this(null);
    }

    public telaListaProdutos(telaMenu parent) {
        this.parent = parent;
        initComponents();
        tblProdutos.setDefaultEditor(Object.class, null);
        tblProdutos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        carregarTabelaProdutos();
        configurarPesquisaAutomatica();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
    }

    /**
     * Carrega todos os produtos do banco e exibe na tabela.
     */
    public void carregarTabelaProdutos() {
        DefaultTableModel model = (DefaultTableModel) tblProdutos.getModel();
        model.setRowCount(0);

        boolean incluirInativos = cBoxProdutoInativo.isSelected();
        List<Produto> produtos = ProdutoDao.listarTodos(incluirInativos);

        for (Produto p : produtos) {
            model.addRow(new Object[]{
                p.getNomeProduto(),
                String.format("%.2f", p.getPrecoProduto()).replace(".", ","),
                p.isAtivo() ? "Sim" : "Não"
            });
        }
    }

    /**
     * Limpa o campo de pesquisa e recarrega a lista completa.
     */
    public void limparPesquisa() {
        btnPesquisaProduto.setText("");
    }

    /**
     * Configura a pesquisa automática conforme o texto digitado.
     */
    private void configurarPesquisaAutomatica() {
        btnPesquisaProduto.getDocument().addDocumentListener(new DocumentListener() {
            private void aplicarFiltro() {
                String filtro = btnPesquisaProduto.getText();
                if (filtro == null || filtro.isBlank()) {
                    carregarTabelaProdutos();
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
     * Aplica filtro de busca por nome de produto.
     */
    private void filtrarTabela(String filtroNomeProduto) {
        DefaultTableModel model = (DefaultTableModel) tblProdutos.getModel();
        model.setRowCount(0);

        boolean incluirInativos = cBoxProdutoInativo.isSelected();
        List<Produto> produtos = ProdutoDao.listarPorNome(filtroNomeProduto, incluirInativos);

        for (Produto p : produtos) {
            model.addRow(new Object[]{
                p.getNomeProduto(),
                String.format("%.2f", p.getPrecoProduto()).replace(".", ","),
                p.isAtivo() ? "Sim" : "Não"
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnMenu1 = new javax.swing.JButton();
        lblMensagem = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProdutos = new javax.swing.JTable();
        btnAlterarCadProd = new javax.swing.JButton();
        btnExcluirCadProd1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnPesquisaProduto = new javax.swing.JTextField();
        btnnNovoCadProd = new javax.swing.JButton();
        cBoxProdutoInativo = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Lista de produtos");

        jPanel4.setBackground(new java.awt.Color(255, 204, 204));
        jPanel4.setPreferredSize(new java.awt.Dimension(800, 1000));

        jLabel3.setFont(new java.awt.Font("HP Simplified", 1, 50)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(102, 0, 102));
        jLabel3.setText("LISTA PRODUTOS");

        btnMenu1.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        btnMenu1.setForeground(new java.awt.Color(255, 102, 102));
        btnMenu1.setText("MENU");
        btnMenu1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenu1ActionPerformed(evt);
            }
        });

        tblProdutos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nome ", "Preço", "Ativo?"
            }
        ));
        jScrollPane1.setViewportView(tblProdutos);

        btnAlterarCadProd.setBackground(new java.awt.Color(255, 102, 102));
        btnAlterarCadProd.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnAlterarCadProd.setForeground(new java.awt.Color(255, 255, 255));
        btnAlterarCadProd.setText("ALTERAR ");
        btnAlterarCadProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarCadProdActionPerformed(evt);
            }
        });

        btnExcluirCadProd1.setBackground(new java.awt.Color(255, 102, 102));
        btnExcluirCadProd1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnExcluirCadProd1.setForeground(new java.awt.Color(255, 255, 255));
        btnExcluirCadProd1.setText("DESATIVAR");
        btnExcluirCadProd1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirCadProd1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Pesquisa produto por nome:");

        btnnNovoCadProd.setBackground(new java.awt.Color(255, 102, 102));
        btnnNovoCadProd.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnnNovoCadProd.setForeground(new java.awt.Color(255, 255, 255));
        btnnNovoCadProd.setText("CADASTRAR NOVO");
        btnnNovoCadProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnnNovoCadProdActionPerformed(evt);
            }
        });

        cBoxProdutoInativo.setText("Mostrar produto(s) inativo(s)");
        cBoxProdutoInativo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cBoxProdutoInativoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(207, 207, 207))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(btnMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(btnnNovoCadProd)
                                .addContainerGap(37, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cBoxProdutoInativo, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnAlterarCadProd, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnExcluirCadProd1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))))))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(175, 175, 175)
                        .addComponent(lblMensagem))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jLabel1)
                        .addGap(33, 33, 33)
                        .addComponent(btnPesquisaProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel3)
                .addGap(31, 31, 31)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(btnPesquisaProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblMensagem)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(cBoxProdutoInativo)
                        .addGap(71, 71, 71)
                        .addComponent(btnnNovoCadProd)
                        .addGap(33, 33, 33)
                        .addComponent(btnAlterarCadProd)
                        .addGap(36, 36, 36)
                        .addComponent(btnExcluirCadProd1)
                        .addGap(58, 58, 58)
                        .addComponent(btnMenu1))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 792, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMenu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenu1ActionPerformed
        if (parent != null) {
            parent.setVisible(true);
            parent.toFront();
        }
        dispose();

    }//GEN-LAST:event_btnMenu1ActionPerformed
    /**
     * Abre a tela de alteração do produto selecionado.
     */
    private void btnAlterarCadProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarCadProdActionPerformed
        int row = tblProdutos.getSelectedRow();
        if (row >= 0) {
            String nomeProduto = tblProdutos.getValueAt(row, 0).toString();
            Produto p = ProdutoDao.buscarPorNome(nomeProduto);

            if (p != null) {
                telaCadastroProdutos tela = new telaCadastroProdutos(p, this);
                tela.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Produto não encontrado no banco de dados.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um produto para alterar.");
        }
    }//GEN-LAST:event_btnAlterarCadProdActionPerformed
    /**
     * Exclui o produto selecionado após confirmação.
     */
    private void btnExcluirCadProd1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirCadProd1ActionPerformed
        int row = tblProdutos.getSelectedRow();
        if (row >= 0) {
            String nomeProduto = tblProdutos.getValueAt(row, 0).toString();
            int resposta = JOptionPane.showConfirmDialog(this,
                    "Deseja mesmo desativar o produto \"" + nomeProduto + "\"?",
                    "Confirmação",
                    JOptionPane.YES_NO_OPTION);

            if (resposta == JOptionPane.YES_OPTION) {
                ProdutoDao.desativarPorNome(nomeProduto);
                carregarTabelaProdutos();
                JOptionPane.showMessageDialog(this, "Produto desativado com sucesso!");
                carregarTabelaProdutos();

            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um produto para excluir.");
        }
    }//GEN-LAST:event_btnExcluirCadProd1ActionPerformed
    /**
     * Abre a tela de cadastro de um novo produto.
     */
    private void btnnNovoCadProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnNovoCadProdActionPerformed
        telaCadastroProdutos tela = new telaCadastroProdutos((Produto) null, this);
        tela.setVisible(true);
    }//GEN-LAST:event_btnnNovoCadProdActionPerformed

    private void cBoxProdutoInativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cBoxProdutoInativoActionPerformed
        carregarTabelaProdutos();
    }//GEN-LAST:event_cBoxProdutoInativoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterarCadProd;
    private javax.swing.JButton btnExcluirCadProd1;
    private javax.swing.JButton btnMenu1;
    private javax.swing.JTextField btnPesquisaProduto;
    private javax.swing.JButton btnnNovoCadProd;
    private javax.swing.JCheckBox cBoxProdutoInativo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblMensagem;
    private javax.swing.JTable tblProdutos;
    // End of variables declaration//GEN-END:variables
}
