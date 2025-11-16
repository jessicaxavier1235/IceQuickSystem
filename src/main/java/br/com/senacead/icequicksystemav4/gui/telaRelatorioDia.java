package br.com.senacead.icequicksystemav4.gui;

import br.com.senacead.icequicksystemav4.persistencia.JPAUTIL;
import br.com.senacead.icequicksystemav4.persistencia.Pedido;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class telaRelatorioDia extends javax.swing.JFrame {

    private final telaMenu parent;
    private final NumberFormat MONEY = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    private final DateTimeFormatter DF = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public telaRelatorioDia() {
        this(null);
    }

    public telaRelatorioDia(telaMenu parent) {
        this.parent = parent;
        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        atualizarRelatorioDoDia();
        preencherTabelaPedidosDoDia();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnMenu = new javax.swing.JButton();
        lblMensagem = new javax.swing.JLabel();
        lblDataHoje = new javax.swing.JLabel();
        lblTotalPedidos = new javax.swing.JLabel();
        lblTotalVendas = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidosDia = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Relatorio do dia");

        jPanel3.setBackground(new java.awt.Color(255, 204, 204));
        jPanel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        jLabel2.setFont(new java.awt.Font("HP Simplified", 1, 50)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 0, 102));
        jLabel2.setText("RELATORIO DO DIA");

        btnMenu.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(255, 102, 102));
        btnMenu.setText("MENU");
        btnMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuActionPerformed(evt);
            }
        });

        lblDataHoje.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        lblTotalPedidos.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        lblTotalVendas.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N

        tblPedidosDia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Número Pedido", "Data/Hora", "Forma Pagamento", "Total", "Feito por"
            }
        ));
        jScrollPane1.setViewportView(tblPedidosDia);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblMensagem)
                .addGap(451, 451, 451))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(94, 94, 94)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblDataHoje, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblTotalVendas, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(jLabel2))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 569, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(btnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(lblDataHoje, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(lblTotalPedidos, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblMensagem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalVendas, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(btnMenu)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        voltarAoMenu();
    }//GEN-LAST:event_btnMenuActionPerformed

    private void atualizarRelatorioDoDia() {
        List<Pedido> pedidosHoje = RelatorioVendasDao.listarPorData(LocalDate.now());
        if (pedidosHoje.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Nenhum pedido encontrado para hoje.");
        }
        int totalPedidos = pedidosHoje.size();
        double totalVendas = pedidosHoje.stream()
                .mapToDouble(Pedido::getTotal)
                .sum();

        lblDataHoje.setText("Data: " + DF.format(LocalDate.now()));
        lblTotalPedidos.setText("Total de pedidos: " + totalPedidos);
        lblTotalVendas.setText("Total de vendas: " + MONEY.format(totalVendas));
    }

    private void formWindowOpened(java.awt.event.WindowEvent evt) {
        atualizarRelatorioDoDia();
        preencherTabelaPedidosDoDia();
    }

    /**
     * Preenche a tabela com os pedidos do dia.
     */
    private void preencherTabelaPedidosDoDia() {
        List<Pedido> pedidosHoje = RelatorioVendasDao.listarPorData(LocalDate.now());
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblPedidosDia.getModel();
        model.setRowCount(0);

        DateTimeFormatter DFH = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Pedido p : pedidosHoje) {
            String feitoPor = "-";
            if (p.getUsuario() != null) {
                feitoPor = p.getUsuario().getNomeUsuario() + " "
                        + p.getUsuario().getSobrenomeUsuario()
                        + " (" + p.getUsuario().getCargoUsuario() + ")";
            }

            model.addRow(new Object[]{
                p.getNumero(),
                p.getCriadoEm() != null ? p.getCriadoEm().format(DFH) : "-",
                p.getForma() != null ? p.getForma().toString().replace("_", "/") : "-",
                MONEY.format(p.getTotal()),
                feitoPor
            });
        }
    }

    public class RelatorioVendasDao {

        public static List<Pedido> listarPorData(LocalDate data) {
            EntityManager em = JPAUTIL.getEntityManager();
            try {
                // Define o intervalo do dia (00:00 até 23:59:59)
                var inicio = data.atStartOfDay();
                var fim = data.plusDays(1).atStartOfDay();

                TypedQuery<Pedido> query = em.createQuery(
                        "SELECT p FROM Pedido p WHERE p.criadoEm >= :inicio AND p.criadoEm < :fim ORDER BY p.criadoEm DESC",
                        Pedido.class
                );
                query.setParameter("inicio", inicio);
                query.setParameter("fim", fim);

                return query.getResultList();
            } finally {
                JPAUTIL.closeEntityManager(em);
            }
        }
    }

    private void voltarAoMenu() {
        if (parent != null) {          // 'parent' é o menu que abriu esta tela
            parent.setVisible(true);
            parent.toFront();
        }
        dispose();                     // Fecha a janela atual
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMenu;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDataHoje;
    private javax.swing.JLabel lblMensagem;
    private javax.swing.JLabel lblTotalPedidos;
    private javax.swing.JLabel lblTotalVendas;
    private javax.swing.JTable tblPedidosDia;
    // End of variables declaration//GEN-END:variables
}
