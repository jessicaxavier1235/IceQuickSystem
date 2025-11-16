package br.com.senacead.icequicksystemav4.gui;

import br.com.senacead.icequicksystemav4.persistencia.FormaPagamento;
import br.com.senacead.icequicksystemav4.persistencia.ItemPedido;
import br.com.senacead.icequicksystemav4.persistencia.JPAUTIL;
import br.com.senacead.icequicksystemav4.persistencia.Pedido;
import br.com.senacead.icequicksystemav4.persistencia.Produto;
import br.com.senacead.icequicksystemav4.persistencia.ProdutoDao;
import br.com.senacead.icequicksystemav4.persistencia.Usuario;
import br.com.senacead.icequicksystemav4.util.GeradorNumeroPedido;
import jakarta.persistence.EntityManager;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.table.DefaultTableModel;

/**
 * Tela responsável pelo fluxo de criação de pedidos.
 */
public class telaPedidos extends javax.swing.JFrame {

    private final telaMenu parent;
    private final Usuario usuarioLogado;
    private Produto produtoSelecionado;
    private final List<ItemPedido> carrinho = new ArrayList<>();
    private final NumberFormat MONEY = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public telaPedidos(telaMenu parent, Usuario usuarioLogado) {
        this.parent = parent;
        this.usuarioLogado = usuarioLogado;
        initComponents();
        setLocationRelativeTo(parent);
        carregarProdutos();
        configurarSelecaoProduto();
        exibirUsuarioLogado();

        /**
         * Configura spinner nas células de quantidade
         */
        br.com.senacead.icequicksystemav4.util.spinnerEditor editor
                = new br.com.senacead.icequicksystemav4.util.spinnerEditor(0, 100);

        tblResumo.getColumnModel().getColumn(1).setCellEditor(editor);
        tblResumo.getColumnModel().getColumn(1)
                .setCellRenderer(new br.com.senacead.icequicksystemav4.util.spinnerRenderer(0, 100));

        /**
         * Listener do spinner: reage em tempo real quando o valor muda
         */
        ((javax.swing.JSpinner) editor.getTableCellEditorComponent(tblResumo, 1, true, 0, 1))
                .addChangeListener(e -> {
                    int linha = tblResumo.getEditingRow();

                    // 🔹 Se nenhuma linha está sendo editada, sai do listener
                    if (linha < 0 || linha >= carrinho.size()) {
                        return;
                    }

                    try {
                        int novaQtd = (int) ((javax.swing.JSpinner) e.getSource()).getValue();

                        if (novaQtd == 0) {
                            // 🔹 Captura o produto antes de remover
                            Produto produtoRemovido = carrinho.get(linha).getProduto();
                            String nomeProduto = produtoRemovido.getNomeProduto();

                            int opt = JOptionPane.showConfirmDialog(
                                    this,
                                    "Deseja remover o produto \"" + nomeProduto + "\" do pedido?",
                                    "Remover produto",
                                    JOptionPane.YES_NO_OPTION,
                                    JOptionPane.QUESTION_MESSAGE
                            );

                            if (opt == JOptionPane.YES_OPTION) {
                                // 🔹 Cancela edição para evitar conflitos de índice
                                if (tblResumo.isEditing()) {
                                    tblResumo.getCellEditor().cancelCellEditing();
                                }

                                // 🔹 Remove com segurança
                                carrinho.removeIf(it -> it.getProduto().getIdProduto() == produtoRemovido.getIdProduto());

                                // 🔹 Atualiza tabela e total
                                atualizarResumoPedido();
                                return; // encerra aqui
                            } else {
                                // 🔹 Se o usuário cancelar, restaura 1 unidade
                                ((javax.swing.JSpinner) e.getSource()).setValue(1);
                                tblResumo.setValueAt(1, linha, 1);
                                return;
                            }
                        }

                        // 🔹 Atualiza normalmente subtotal e total
                        carrinho.get(linha).setQtdePedidaProduto(novaQtd);
                        tblResumo.setValueAt(MONEY.format(carrinho.get(linha).getSubtotal()), linha, 3);
                        lblTotal.setText(MONEY.format(getTotalAtual()));

                    } catch (Exception ignored) {
                    }
                });
    }

    /**
     * Configura evento de seleção de produto na tabela.
     */
    private void configurarSelecaoProduto() {
        tblProdutos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int linha = tblProdutos.getSelectedRow();
                if (linha >= 0) {
                    String nome = (String) tblProdutos.getValueAt(linha, 0);
                    String precoStr = (String) tblProdutos.getValueAt(linha, 1);

                    produtoSelecionado = ProdutoDao.buscarPorNome(nome);
                    lblProdutoSelecionado.setText(nome + " — " + precoStr);
                }
            }
        });
    }

    /**
     * Carrega os produtos do banco de dados na tabela.
     */
    private void carregarProdutos() {
        List<Produto> produtos = ProdutoDao.listarTodos(false);

        DefaultTableModel model = (DefaultTableModel) tblProdutos.getModel();
        model.setRowCount(0);

        for (Produto p : produtos) {
            model.addRow(new Object[]{
                p.getNomeProduto(),
                String.format("R$ %.2f", p.getPrecoProduto())
            });
        }
    }

    /**
     * Exibe no console o usuário logado (para depuração).
     */
    private void exibirUsuarioLogado() {
        if (usuarioLogado != null) {

            System.out.println("✅ Usuário logado: "
                    + usuarioLogado.getNomeUsuario() + " "
                    + usuarioLogado.getSobrenomeUsuario()
                    + " (" + usuarioLogado.getCargoUsuario() + ")");
        } else {
            System.out.println("⚠ Nenhum usuário logado.");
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
        tblProdutos = new javax.swing.JTable();
        btnAdicionarAoPedido = new javax.swing.JButton();
        btnFinalizarPedido = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblResumo = new javax.swing.JTable();
        lblProdutoSelecionado = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cmbFormaPagamento = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        lblPrecoTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pedidos");

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));

        jLabel2.setFont(new java.awt.Font("HP Simplified", 1, 50)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 0, 102));
        jLabel2.setText("PEDIDOS");

        btnMenu.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(255, 102, 102));
        btnMenu.setText("MENU");
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        tblProdutos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nome ", "Preço"
            }
        ));
        jScrollPane1.setViewportView(tblProdutos);

        btnAdicionarAoPedido.setBackground(new java.awt.Color(255, 102, 102));
        btnAdicionarAoPedido.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAdicionarAoPedido.setForeground(new java.awt.Color(255, 255, 255));
        btnAdicionarAoPedido.setText("ADICIONAR AO PEDIDO");
        btnAdicionarAoPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarAoPedidoActionPerformed(evt);
            }
        });

        btnFinalizarPedido.setBackground(new java.awt.Color(102, 0, 102));
        btnFinalizarPedido.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btnFinalizarPedido.setForeground(new java.awt.Color(255, 255, 255));
        btnFinalizarPedido.setText("FINALIZAR PEDIDO");
        btnFinalizarPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarPedidoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("HP Simplified", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(204, 0, 204));
        jLabel3.setText("RESUMO PEDIDO");

        tblResumo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Produto", "Quantidade", "Unitário", " Subtotal"
            }
        ));
        jScrollPane2.setViewportView(tblResumo);

        lblProdutoSelecionado.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("PRODUTO SELECIONADO:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("TOTAL:");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone_loja.png"))); // NOI18N
        jLabel7.setText("jLabel7");

        cmbFormaPagamento.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PIX", "CREDITO", "DEBITO", "VR_VA", "DINHEIRO" }));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("FORMA DE PAGAMENTO:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(76, 76, 76)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lblProdutoSelecionado, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(31, 31, 31)
                                .addComponent(btnAdicionarAoPedido))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(53, 53, 53)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel1))))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(311, 311, 311)
                                .addComponent(lblMensagem))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(lblPrecoTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(56, 56, 56)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel6)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                                        .addGap(0, 0, Short.MAX_VALUE)
                                                        .addComponent(lblTotal))
                                                    .addComponent(jLabel9)))
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel8)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(cmbFormaPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                                .addGap(0, 6, Short.MAX_VALUE)
                                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addGap(0, 78, Short.MAX_VALUE))))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnFinalizarPedido)
                        .addGap(120, 120, 120))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(110, 110, 110))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 491, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblMensagem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnFinalizarPedido)
                            .addComponent(btnMenu))
                        .addGap(38, 38, 38))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(28, 28, 28)
                        .addComponent(lblProdutoSelecionado, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(43, 43, 43)
                        .addComponent(btnAdicionarAoPedido)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel7)
                        .addGap(87, 87, 87))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(428, 428, 428)
                                .addComponent(lblTotal))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(jLabel9)
                                        .addGap(11, 11, 11))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel6)
                                            .addComponent(lblPrecoTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbFormaPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addGap(99, 99, 99))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 720, javax.swing.GroupLayout.PREFERRED_SIZE)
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
     * Adiciona o produto selecionado ao carrinho.
     */
    private void btnAdicionarAoPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarAoPedidoActionPerformed
        if (produtoSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Selecione um produto antes de adicionar.");
            return;
        }

        ItemPedido existente = carrinho.stream()
                .filter(it -> it.getProduto().getIdProduto() == produtoSelecionado.getIdProduto())
                .findFirst()
                .orElse(null);

        if (existente == null) {

            ItemPedido novoItem = new ItemPedido(produtoSelecionado, 1, produtoSelecionado.getPrecoProduto());
            carrinho.add(novoItem);
        } else {

            existente.setQtdePedidaProduto(existente.getQtdePedidaProduto() + 1);
        }

        atualizarResumoPedido();

        JOptionPane.showMessageDialog(
                this,
                "✅ Uma unidade de '" + produtoSelecionado.getNomeProduto()
                + "' (" + MONEY.format(produtoSelecionado.getPrecoProduto()) + ") foi adicionada ao pedido.\n\n"
                + "Para adicionar mais unidades, use o campo de quantidade na tabela de resumo.",
                "Produto adicionado!",
                JOptionPane.INFORMATION_MESSAGE
        );

        tblProdutos.clearSelection();
        lblProdutoSelecionado.setText("-");
        produtoSelecionado = null;
    }//GEN-LAST:event_btnAdicionarAoPedidoActionPerformed
    /**
     * Finaliza o pedido, gera o resumo e salva no banco de dados.
     */
    private void btnFinalizarPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarPedidoActionPerformed
        if (carrinho.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum item no pedido.");
            return;
        }

        String forma = (String) cmbFormaPagamento.getSelectedItem();
        FormaPagamento fp = FormaPagamento.valueOf(forma.toUpperCase());

        double total = getTotalAtual();
        Double valorRecebido = fp == FormaPagamento.DINHEIRO ? solicitarValorRecebido(total) : null;

        if (valorRecebido == null && fp == FormaPagamento.DINHEIRO) {
            return;
        }

        String numeroPedido = br.com.senacead.icequicksystemav4.util.GeradorNumeroPedido.gerar();

        StringBuilder resumo = new StringBuilder();
        resumo.append("===== RESUMO DO PEDIDO =====\n");

        String dataHora = java.time.format.DateTimeFormatter
                .ofPattern("dd/MM/yyyy HH:mm")
                .format(java.time.LocalDateTime.now());
        resumo.append("Data e hora: ").append(dataHora).append("\n");

        resumo.append("Número do pedido: ").append(numeroPedido).append("\n");
        resumo.append("Forma de pagamento: ").append(forma).append("\n\n");

        for (ItemPedido it : carrinho) {
            resumo.append(it.getProduto().getNomeProduto())
                    .append(" x ").append(it.getQtdePedidaProduto())
                    .append(" — ").append(MONEY.format(it.getSubtotal()))
                    .append("\n");
        }

        resumo.append("\nTotal: ").append(MONEY.format(total)).append("\n");

        if (fp == FormaPagamento.DINHEIRO) {
            double troco = valorRecebido - total;

            resumo.append("Valor recebido: ")
                    .append(MONEY.format(valorRecebido))
                    .append("\n");

            resumo.append("Troco: ")
                    .append(MONEY.format(troco))
                    .append("\n");
        }

        if (usuarioLogado != null) {
            resumo.append("\nPedido feito por: ")
                    .append(usuarioLogado.getNomeUsuario()).append(" ")
                    .append(usuarioLogado.getSobrenomeUsuario())
                    .append(" (").append(usuarioLogado.getCargoUsuario()).append(")\n");
        }

        JTextArea area = new JTextArea(resumo.toString(), 20, 50);
        area.setEditable(false);
        area.setFont(new java.awt.Font("monospaced", java.awt.Font.PLAIN, 13));
        JScrollPane sp = new JScrollPane(area);
        JOptionPane.showMessageDialog(
                this, sp, "Pedido Finalizado", JOptionPane.INFORMATION_MESSAGE
        );

        Pedido pedido = new Pedido();
        pedido.setItens(new ArrayList<>(carrinho));
        pedido.setForma(fp);
        pedido.setValorRecebido(valorRecebido);
        pedido.setTotal(total);
        pedido.setNumero(numeroPedido);
        pedido.setCriadoEm(LocalDateTime.now());
        pedido.setUsuario(usuarioLogado);

        salvarPedidoNoBanco(pedido);

        carrinho.clear();
        atualizarResumoPedido();
        lblProdutoSelecionado.setText("-");
        cmbFormaPagamento.setSelectedIndex(0);
    }//GEN-LAST:event_btnFinalizarPedidoActionPerformed
    /**
     * Persiste o pedido no banco de dados usando JPA.
     */
    private void salvarPedidoNoBanco(Pedido pedido) {
        EntityManager em = JPAUTIL.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(pedido);
            em.getTransaction().commit();
            JOptionPane.showMessageDialog(
                    this,
                    "Pedido salvo com sucesso por "
                    + usuarioLogado.getNomeUsuario() + " " + usuarioLogado.getSobrenomeUsuario()
                    + " (" + usuarioLogado.getCargoUsuario() + ")!"
            );
        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(this, "Erro ao salvar pedido: " + e.getMessage());
        } finally {
            JPAUTIL.closeEntityManager(em);
        }
    }

    /**
     * Solicita valor recebido (somente para pagamento em dinheiro).
     */
    private Double solicitarValorRecebido(double total) {
        String in = JOptionPane.showInputDialog(this, "Valor recebido em dinheiro:", "0,00");
        if (in == null) {
            return null;
        }

        in = in.replace(".", "").replace(",", ".").trim();
        try {
            return Double.parseDouble(in);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Valor inválido.");
            return null;
        }
    }

    /**
     * Retorna o valor total atual do carrinho.
     */
    private double getTotalAtual() {
        return carrinho.stream().mapToDouble(ItemPedido::getSubtotal).sum();
    }

    /**
     * Atualiza a tabela de resumo e o total exibido.
     */
    private void atualizarResumoPedido() {
        DefaultTableModel model = (DefaultTableModel) tblResumo.getModel();

        if (tblResumo.isEditing()) {
            var editor = tblResumo.getCellEditor();
            if (editor != null) {
                try {
                    editor.cancelCellEditing();
                } catch (Exception ignored) {
                }
            }
        }

        model.setRowCount(0);

        for (ItemPedido it : carrinho) {
            int quantidade = it.getQtdePedidaProduto();
            if (quantidade <= 0) {
                quantidade = 1;
                it.setQtdePedidaProduto(1);
            }

            model.addRow(new Object[]{
                it.getProduto().getNomeProduto(),
                quantidade,
                MONEY.format(it.getPrecoUnitario()),
                MONEY.format(it.getSubtotal())
            });
        }

        lblTotal.setText(MONEY.format(getTotalAtual()));
        tblResumo.revalidate();
        tblResumo.repaint();

    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarAoPedido;
    private javax.swing.JButton btnFinalizarPedido;
    private javax.swing.JButton btnMenu;
    private javax.swing.JComboBox<String> cmbFormaPagamento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblMensagem;
    private javax.swing.JLabel lblPrecoTotal;
    private javax.swing.JLabel lblProdutoSelecionado;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTable tblProdutos;
    private javax.swing.JTable tblResumo;
    // End of variables declaration//GEN-END:variables
}
