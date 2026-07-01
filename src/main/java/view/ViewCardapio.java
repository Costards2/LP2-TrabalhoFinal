package view;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import model.Cliente;
import model.PedidoCliente;

/**
 * Tela de visualização do cardápio e realização de pedidos.
 * @author costard
 */
public class ViewCardapio extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewCardapio.class.getName());
    
    private model.Restaurante restaurante;
    private double valorTotalPedido = 0.0;

    public ViewCardapio() {
        initComponents();
        configurarPropriedadesTabelas();
    }
    
    public ViewCardapio(model.Restaurante restaurante) {
        initComponents();
        this.restaurante = restaurante;
        
        this.setSize(1324, 824);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null); 
        
        configurarPropriedadesTabelas();
        carregarDadosCardapio();
        carregarClientes();
    }

    private void configurarPropriedadesTabelas() {
        jTable2.getTableHeader().setReorderingAllowed(false);
        jTable3.getTableHeader().setReorderingAllowed(false);
        jTable5.getTableHeader().setReorderingAllowed(false);
    }

    private void carregarDadosCardapio() {
        if (restaurante == null) return;

        DefaultTableModel modeloComidas = (DefaultTableModel) jTable2.getModel();
        modeloComidas.setRowCount(0); 
        for (model.ItemComida comida : restaurante.getComidas()) {
            modeloComidas.addRow(new Object[]{
                comida.getNome(),
                comida.getDescricao(),
                comida.getIngredientes(),
                String.format("R$ %.2f", comida.getPreco())
            });
        }
        
        DefaultTableModel modeloBebidas = (DefaultTableModel) jTable3.getModel();
        modeloBebidas.setRowCount(0); 
        for (model.ItemBebida bebida : restaurante.getBebidas()) {
            modeloBebidas.addRow(new Object[]{
                bebida.getNome(),
                bebida.getFornecedor(),
                String.format("R$ %.2f", bebida.getPreco())
            });
        }
    }

    private void carregarClientes() {
        if (restaurante == null) return;
        
        javax.swing.DefaultComboBoxModel<Cliente> model = new javax.swing.DefaultComboBoxModel<>();
        for (Cliente c : restaurante.getClientesAtivos()) {
            model.addElement(c);
        }
        // Aplicamos o modelo (usando raw type ou ignorando warning se a GUI gerar String genérico)
        jComboBox1.setModel((javax.swing.ComboBoxModel) model);
        
        // Renderizador para exibir apenas o nome no ComboBox
        jComboBox1.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Cliente) {
                    setText(((Cliente) value).getNome());
                }
                return this;
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        jSpinner1 = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        jTable5 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(new java.awt.Dimension(1324, 824));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 0, 36)); // NOI18N
        jLabel1.setText("Cardápio");
        jLabel1.setToolTipText("");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(568, 16, 150, 47);

        jLabel4.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Bebidas");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(660, 60, 620, 32);

        jLabel5.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Comidas");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(10, 60, 620, 32);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nome", "Descrição", "Ingredientes", "Preço"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable2);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(10, 100, 620, 222);

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome", "Fornecedor", "Preço"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane4.setViewportView(jTable3);

        getContentPane().add(jScrollPane4);
        jScrollPane4.setBounds(660, 100, 620, 222);

        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(1, 1, 99, 1));
        getContentPane().add(jSpinner1);
        jSpinner1.setBounds(126, 338, 129, 22);

        jLabel2.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel2.setText("Cliente:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(680, 340, 80, 24);

        jButton1.setBackground(new java.awt.Color(51, 255, 255));
        jButton1.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        jButton1.setText("Adicionar ao pedido");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(275, 340, 230, 24);

        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nome", "Descrição", "Ingredientes", "Preço"
            }
        ));
        jScrollPane5.setViewportView(jTable4);

        getContentPane().add(jScrollPane5);
        jScrollPane5.setBounds(0, 0, 0, 0);

        jLabel6.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel6.setText(" ");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(0, 0, 0, 0);

        jLabel7.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel7.setText("Meu carrinho");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(10, 370, 1270, 32);

        jTable5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Preço unitário", "Quantidade", "Preço total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane6.setViewportView(jTable5);

        getContentPane().add(jScrollPane6);
        jScrollPane6.setBounds(10, 410, 1270, 210);

        jLabel3.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Total: R$ 0,00");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(10, 630, 1270, 32);

        jButton2.setBackground(new java.awt.Color(51, 255, 51));
        jButton2.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        jButton2.setText("Fazer pedido");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(10, 680, 1270, 39);

        jLabel8.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel8.setText("Quantidade:");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(10, 340, 114, 24);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox1);
        jComboBox1.setBounds(760, 340, 230, 24);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int[] linhasComidas = jTable2.getSelectedRows();
        int[] linhasBebidas = jTable3.getSelectedRows();
        
        if (linhasComidas.length == 0 && linhasBebidas.length == 0) {
            JOptionPane.showMessageDialog(this, "Selecione ao menos um item!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int quantidade = (int) jSpinner1.getValue();
        DefaultTableModel carrinhoModel = (DefaultTableModel) jTable5.getModel();

        for (int linha : linhasComidas) {
            double preco = Double.parseDouble(jTable2.getValueAt(linha, 3).toString().replaceAll("[^0-9,.]", "").replace(",", "."));
            carrinhoModel.addRow(new Object[]{jTable2.getValueAt(linha, 0), String.format("R$ %.2f", preco), quantidade, String.format("R$ %.2f", preco * quantidade)});
            valorTotalPedido += (preco * quantidade);
        }

        for (int linha : linhasBebidas) {
            double preco = Double.parseDouble(jTable3.getValueAt(linha, 2).toString().replaceAll("[^0-9,.]", "").replace(",", "."));
            carrinhoModel.addRow(new Object[]{jTable3.getValueAt(linha, 0), String.format("R$ %.2f", preco), quantidade, String.format("R$ %.2f", preco * quantidade)});
            valorTotalPedido += (preco * quantidade);
        }

        jLabel3.setText(String.format("Total Pedido: R$ %.2f", valorTotalPedido));
        jTable2.clearSelection();
        jTable3.clearSelection();
        jSpinner1.setValue(1);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (jTable5.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Carrinho vazio!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Verifica se há um cliente selecionado
        Object selecionado = jComboBox1.getSelectedItem();
        if (!(selecionado instanceof Cliente)) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente válido!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Cliente clienteSelecionado = (Cliente) selecionado;
        int idPedido = (int) (System.currentTimeMillis() % 100000); // Gera um ID temporário simples
        
        PedidoCliente novoPedido = new PedidoCliente(idPedido); 
        novoPedido.setValorTotal((float) valorTotalPedido);
        
        clienteSelecionado.getConta().addPedido(novoPedido);

        JOptionPane.showMessageDialog(this, "Pedido #" + idPedido + " registrado para: " + clienteSelecionado.getNome() + 
                                            "\nTotal do pedido: R$ " + String.format("%.2f", valorTotalPedido));
                                            
        ((DefaultTableModel) jTable5.getModel()).setRowCount(0);
        valorTotalPedido = 0.0;
        jLabel3.setText("Total Pedido: R$ 0,00");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // Pode ser utilizado para atualizar informações se o cliente mudar
    }//GEN-LAST:event_jComboBox1ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ViewCardapio().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    private javax.swing.JTable jTable5;
    // End of variables declaration//GEN-END:variables
}