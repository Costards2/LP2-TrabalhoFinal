package view;

import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Cliente;
import model.PedidoCliente;
import model.Restaurante;

/**
 * Tela de visualização da conta do cliente com suporte a bônus.
 * @author costard
 */
public class TelaConta extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaConta.class.getName());
    
    private Restaurante restaurante;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblFundo;

    public TelaConta(Restaurante restaurante) {
        this.restaurante = restaurante;
        initComponents();
        
        // Configuração de tamanho padrão do sistema
        this.setSize(600, 484);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null);
        
        setupBackgroundAndLogo();
        carregarClientes();
    }

    private void setupBackgroundAndLogo() {
        lblFundo = new javax.swing.JLabel();
        getContentPane().add(lblFundo);
        lblFundo.setBounds(0, 0, getWidth(), getHeight());
        
        ajustarFundo();
        criarLogo();
    }

    private void carregarClientes() {
        if (restaurante == null) return;
        
        javax.swing.DefaultComboBoxModel<Cliente> model = new javax.swing.DefaultComboBoxModel<>();
        for (Cliente c : restaurante.getClientesAtivos()) {
            model.addElement(c);
        }
        comboClientes.setModel((javax.swing.ComboBoxModel) model);
        
        comboClientes.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Cliente) {
                    setText(((Cliente) value).getNome());
                }
                return this;
            }
        });
        
        Cliente c = (Cliente) comboClientes.getSelectedItem();
        if (c != null) {
            txtNome.setText(c.getNome());
            txtBonus.setText(String.format("R$ %.2f", c.getBonus()));
            atualizarTabela(c);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        comboClientes = new javax.swing.JComboBox<>();
        txtNome = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtBonus = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Conta do cliente");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel2.setText("Nome:");

        comboClientes.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        comboClientes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboClientes.addActionListener(this::comboClientesActionPerformed);

        txtNome.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel4.setText("Bônus Disponível:");

        txtBonus.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null}
            },
            new String [] {
                "Total Bruto", "valor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.setMinimumSize(new java.awt.Dimension(30, 30));
        jScrollPane2.setViewportView(jTable2);

        jButton1.setText("Ir para pagamento");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jCheckBox1.setText("Aplicar Bônus");
        jCheckBox1.addActionListener(this::jCheckBox1ActionPerformed);

        jLabel3.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel3.setText("Cliente:");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Total"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Float.class
            };
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setShowGrid(false);
        jScrollPane3.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jCheckBox1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtBonus, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(47, 47, 47))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(comboClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jButton1)))
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNome)
                    .addComponent(jLabel4)
                    .addComponent(txtBonus))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCheckBox1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void comboClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboClientesActionPerformed
        // TODO add your handling code here:
        Cliente c = (Cliente) comboClientes.getSelectedItem();
        if (c != null) {
            txtNome.setText(c.getNome());
            txtBonus.setText(String.format("R$ %.2f", c.getBonus()));
            atualizarTabela(c);
        }
    }//GEN-LAST:event_comboClientesActionPerformed

    private void atualizarTabela(Cliente c) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        float total = 0;
        for (PedidoCliente p : c.getConta().getPedidos()) {
            model.addRow(new Object[]{"Pedido #" + p.getId(), p.getValorTotal()});
            total += p.getValorTotal();
        }
        
        jTable2.setValueAt(String.format("R$ %.2f", total), 0, 0);
        
        if(jCheckBox1.isSelected()){
            jTable2.setValueAt(String.format("R$ %.2f", (total - c.getBonusAcumulado() > 0) ? total - c.getBonusAcumulado():0.0f), 0, 1);
        } else {
            jTable2.setValueAt(String.format("R$ %.2f", total), 0, 1);
        }
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        
        Cliente clienteSelecionado = (Cliente) comboClientes.getSelectedItem();
        
        if (clienteSelecionado == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione um cliente primeiro.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }else if(clienteSelecionado.getConta().getValor() == 0) {
            JOptionPane.showMessageDialog(this, "Por favor, faça um pedido antes!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        for(PedidoCliente p : clienteSelecionado.getConta().getListaPedidos()) {
            if(p.getStatusPedido().equals("Aberto")) {
                JOptionPane.showMessageDialog(this, "Todos os pedidos devem ser entregues!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        
        JOptionPane.showMessageDialog(this, "Redirecionando para pagamento...");
        
        // 2. Verifica se a checkbox do bônus está marcada
        boolean usarBonus = jCheckBox1.isSelected();
        
        // 3. Instancia a tela de Pagamento usando o Construtor 2
        Pagamento telaPagamento = new Pagamento(restaurante, clienteSelecionado, usarBonus);
        telaPagamento.setVisible(true);
        
        // 4. (Opcional) Fecha a tela de Conta após abrir a de pagamento
        this.dispose();
    }

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {
        Cliente clienteSelecionado = (Cliente) comboClientes.getSelectedItem();
        
        if(clienteSelecionado != null) {
            atualizarTabela(clienteSelecionado);
        } 
    }

    private void ajustarFundo() {
        if (lblFundo == null) return;
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/default.png");
        int larguraP = getWidth();
        int alturaP = getHeight();
        if (larguraP > 0 && alturaP > 0) {
            Image img = referencia.getImage().getScaledInstance(larguraP, alturaP, Image.SCALE_SMOOTH);
            lblFundo.setIcon(new ImageIcon(img));
            lblFundo.setBounds(0, 0, larguraP, alturaP);
            getContentPane().setComponentZOrder(lblFundo, getContentPane().getComponentCount() - 1);
        }
    }
    
    private void criarLogo() {
        ImageIcon ref = new ImageIcon("src/main/java/view/Images/logo_sembck.png");
        int w = 120;
        int h = (ref.getIconHeight() * w) / ref.getIconWidth();
        BufferedImage bi = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = bi.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.drawImage(ref.getImage(), 0, 0, w, h, null);
        g.dispose();
        lblLogo = new JLabel(new ImageIcon(bi));
        lblLogo.setBounds((getWidth() - w) / 2, 2, w, h);
        getContentPane().add(lblLogo);
        getContentPane().setComponentZOrder(lblLogo, 0);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> comboClientes;
    private javax.swing.JButton jButton1;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel txtBonus;
    private javax.swing.JLabel txtNome;
    // End of variables declaration//GEN-END:variables
}