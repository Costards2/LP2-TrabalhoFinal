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
        this.setSize(688, 513);            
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
        comboClientes = new javax.swing.JComboBox<>();
        txtNome = new javax.swing.JLabel();
        lblBonus = new javax.swing.JLabel();
        txtBonus = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelaValoresBrutoFinal = new javax.swing.JTable();
        buttonPagamento = new javax.swing.JButton();
        checkBoxAplicBonus = new javax.swing.JCheckBox();
        jLabel3 = new javax.swing.JLabel();
        tabelaPedidosConta = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tw Cen MT", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Conta do cliente");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(240, 100, 253, 32);

        comboClientes.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        comboClientes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboClientes.addActionListener(this::comboClientesActionPerformed);
        getContentPane().add(comboClientes);
        comboClientes.setBounds(150, 140, 180, 23);

        txtNome.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        getContentPane().add(txtNome);
        txtNome.setBounds(284, 151, 116, 0);

        lblBonus.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        lblBonus.setText("Bônus Disponível:");
        getContentPane().add(lblBonus);
        lblBonus.setBounds(100, 180, 200, 19);

        txtBonus.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        getContentPane().add(txtBonus);
        txtBonus.setBounds(626, 151, 120, 0);

        tabelaValoresBrutoFinal.setModel(new javax.swing.table.DefaultTableModel(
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
        tabelaValoresBrutoFinal.setMinimumSize(new java.awt.Dimension(30, 30));
        jScrollPane2.setViewportView(tabelaValoresBrutoFinal);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(335, 363, 278, 60);

        buttonPagamento.setText("Ir para pagamento");
        buttonPagamento.addActionListener(this::buttonPagamentoActionPerformed);
        getContentPane().add(buttonPagamento);
        buttonPagamento.setBounds(470, 430, 140, 23);

        checkBoxAplicBonus.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        checkBoxAplicBonus.setText("Aplicar Bônus");
        checkBoxAplicBonus.addActionListener(this::checkBoxAplicBonusActionPerformed);
        getContentPane().add(checkBoxAplicBonus);
        checkBoxAplicBonus.setBounds(98, 363, 130, 23);

        jLabel3.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        jLabel3.setText("Cliente:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(100, 140, 60, 28);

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
        tabelaPedidosConta.setViewportView(jTable1);

        getContentPane().add(tabelaPedidosConta);
        tabelaPedidosConta.setBounds(98, 201, 515, 150);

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
        
        lblBonus.setText(String.format("Bonus disponível: R$ %.2f", c.getBonus()));
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        float total = 0;
        for (PedidoCliente p : c.getConta().getPedidos()) {
            model.addRow(new Object[]{"Pedido #" + p.getId(), p.getValorTotal()});
            total += p.getValorTotal();
        }
        
        tabelaValoresBrutoFinal.setValueAt(String.format("R$ %.2f", total), 0, 0);
        
        if(checkBoxAplicBonus.isSelected()){
            tabelaValoresBrutoFinal.setValueAt(String.format("R$ %.2f", (total - c.getBonusAcumulado() > 0) ? total - c.getBonusAcumulado():0.0f), 0, 1);
        } else {
            tabelaValoresBrutoFinal.setValueAt(String.format("R$ %.2f", total), 0, 1);
        }
    }

    private void buttonPagamentoActionPerformed(java.awt.event.ActionEvent evt) {
        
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
        
        // Verifica se a checkbox do bônus está marcada
        boolean usarBonus = checkBoxAplicBonus.isSelected();
        
        // Instancia a tela de Pagamento usando o Construtor 2
        Pagamento telaPagamento = new Pagamento(restaurante, clienteSelecionado, usarBonus);
        telaPagamento.setVisible(true);
        
        // Fecha a tela de Conta após abrir a de pagamento
        this.dispose();
    }

    private void checkBoxAplicBonusActionPerformed(java.awt.event.ActionEvent evt) {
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
    private javax.swing.JButton buttonPagamento;
    private javax.swing.JCheckBox checkBoxAplicBonus;
    private javax.swing.JComboBox<String> comboClientes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblBonus;
    private javax.swing.JScrollPane tabelaPedidosConta;
    private javax.swing.JTable tabelaValoresBrutoFinal;
    private javax.swing.JLabel txtBonus;
    private javax.swing.JLabel txtNome;
    // End of variables declaration//GEN-END:variables
}