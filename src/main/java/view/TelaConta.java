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
        this.setSize(1324, 824);            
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
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tw Cen MT", 1, 36));
        jLabel1.setText("CONTA DO CLIENTE");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(500, 50, 320, 40);

        jLabel2.setText("Selecionar Cliente:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(40, 150, 120, 20);

        comboClientes.addActionListener(this::comboClientesActionPerformed);
        getContentPane().add(comboClientes);
        comboClientes.setBounds(170, 150, 200, 30);

        txtNome.setText("Nome: -");
        getContentPane().add(txtNome);
        txtNome.setBounds(40, 200, 300, 20);

        jLabel4.setText("Bônus Disponível:");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(850, 200, 110, 20);

        txtBonus.setText("R$ 0,00");
        getContentPane().add(txtBonus);
        txtBonus.setBounds(970, 200, 100, 20);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Item", "Qtde", "Valor Unitario", "Total" }
        ));
        jScrollPane1.setViewportView(jTable1);
        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(40, 250, 1240, 250);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {{"Total Bruto", "0.00"}},
            new String [] { "Descrição", "Valor" }
        ));
        jScrollPane2.setViewportView(jTable2);
        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(900, 520, 380, 80);

        jButton1.setText("Ir para pagamento");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        getContentPane().add(jButton1);
        jButton1.setBounds(1100, 650, 180, 40);

        jCheckBox1.setText("Aplicar Bônus");
        jCheckBox1.addActionListener(this::jCheckBox1ActionPerformed);
        getContentPane().add(jCheckBox1);
        jCheckBox1.setBounds(40, 520, 150, 25);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void comboClientesActionPerformed(java.awt.event.ActionEvent evt) {
        Cliente c = (Cliente) comboClientes.getSelectedItem();
        if (c != null) {
            txtNome.setText("Nome: " + c.getNome());
            txtBonus.setText(String.format("R$ %.2f", c.getBonus()));
            atualizarTabela(c);
        }
    }

    private void atualizarTabela(Cliente c) {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        float total = 0;
        for (PedidoCliente p : c.getConta().getPedidos()) {
            model.addRow(new Object[]{"Pedido #" + p.getId(), 1, p.getValorTotal(), p.getValorTotal()});
            total += p.getValorTotal();
        }
        jTable2.setValueAt(String.format("R$ %.2f", total), 0, 1);
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        JOptionPane.showMessageDialog(this, "Redirecionando para pagamento...");
    }

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {
        // Implementar lógica de desconto no total da jTable2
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
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel txtBonus;
    private javax.swing.JLabel txtNome;
    // End of variables declaration//GEN-END:variables
}