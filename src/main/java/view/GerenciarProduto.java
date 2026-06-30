package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.ItemBebida;
import model.ItemComida;
import model.Restaurante;

/**
 * Tela responsável pelo gerenciamento de produtos (Comidas e Bebidas) do restaurante.
 * @author costard
 */
public class GerenciarProduto extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GerenciarProduto.class.getName());
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblFundo;
    private Restaurante restaurante;

    public GerenciarProduto(Restaurante restaurante) {
        initComponents();
        
        this.setSize(1324, 824);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null);
        
        this.restaurante = restaurante;
        
        setupBackgroundAndLogo();
        carregarTabelas();
    }

    private void setupBackgroundAndLogo() {
        lblFundo = new javax.swing.JLabel();
        getContentPane().add(lblFundo);
        lblFundo.setBounds(0, 0, getWidth(), getHeight());
        
        ajustarFundo();
        criarLogo();
    }

    private void carregarTabelas() {
        if (restaurante == null) return;

        DefaultTableModel modeloComidas = (DefaultTableModel) jTable4.getModel();
        modeloComidas.setRowCount(0); 
        for (ItemComida comida : restaurante.getComidas()) {
            modeloComidas.addRow(new Object[]{
                comida.getNome(),
                comida.getDescricao(),
                comida.getIngredientes(),
                String.format("R$ %.2f", comida.getPreco())
            });
        }
        
        DefaultTableModel modeloBebidas = (DefaultTableModel) jTable2.getModel();
        modeloBebidas.setRowCount(0); 
        for (ItemBebida bebida : restaurante.getBebidas()) {
            modeloBebidas.addRow(new Object[]{
                bebida.getNome(),
                bebida.getFornecedor(),
                String.format("R$ %.2f", bebida.getPreco())
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Titulo = new javax.swing.JLabel();
        lbBebidas = new javax.swing.JLabel();
        comidasIncluirButton = new javax.swing.JButton();
        comidasExcluirButton = new javax.swing.JButton();
        tabelaComidas = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        tabelaBebidas = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        lbComidas = new javax.swing.JLabel();
        bebidasIncluirButton = new javax.swing.JButton();
        bebidasExcluirButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(null);

        Titulo.setFont(new java.awt.Font("Liberation Sans", 0, 36));
        Titulo.setText("Gerenciar Produto");
        getContentPane().add(Titulo);
        Titulo.setBounds(500, 150, 320, 40);

        lbBebidas.setFont(new java.awt.Font("Liberation Sans", 0, 24));
        lbBebidas.setText("Bebidas");
        getContentPane().add(lbBebidas);
        lbBebidas.setBounds(80, 450, 100, 30);

        comidasIncluirButton.setText("Incluir");
        comidasIncluirButton.addActionListener(this::comidasIncluirButtonActionPerformed);
        getContentPane().add(comidasIncluirButton);
        comidasIncluirButton.setBounds(850, 250, 80, 30);

        comidasExcluirButton.setText("Excluir");
        comidasExcluirButton.addActionListener(this::comidasExcluirButtonActionPerformed);
        getContentPane().add(comidasExcluirButton);
        comidasExcluirButton.setBounds(850, 300, 80, 30);

        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Nome", "Descrição", "Ingredientes", "Preço" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        tabelaComidas.setViewportView(jTable4);
        getContentPane().add(tabelaComidas);
        tabelaComidas.setBounds(80, 250, 740, 150);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Nome", "Fornecedor", "Preço" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        tabelaBebidas.setViewportView(jTable2);
        getContentPane().add(tabelaBebidas);
        tabelaBebidas.setBounds(80, 490, 740, 150);

        lbComidas.setFont(new java.awt.Font("Liberation Sans", 0, 24));
        lbComidas.setText("Comidas");
        getContentPane().add(lbComidas);
        lbComidas.setBounds(80, 210, 100, 30);

        bebidasIncluirButton.setText("Incluir");
        bebidasIncluirButton.addActionListener(this::bebidasIncluirButtonActionPerformed);
        getContentPane().add(bebidasIncluirButton);
        bebidasIncluirButton.setBounds(850, 490, 80, 30);

        bebidasExcluirButton.setText("Excluir");
        bebidasExcluirButton.addActionListener(this::bebidasExcluirButtonActionPerformed);
        getContentPane().add(bebidasExcluirButton);
        bebidasExcluirButton.setBounds(850, 540, 80, 30);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void comidasIncluirButtonActionPerformed(java.awt.event.ActionEvent evt) {
        CadastroComida telaCadastroComida = new CadastroComida(this.restaurante);
        telaCadastroComida.setVisible(true);
        telaCadastroComida.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) { carregarTabelas(); }
        });
    }

    private void comidasExcluirButtonActionPerformed(java.awt.event.ActionEvent evt) {
        int linhaSelecionada = jTable4.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma comida!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nomeComida = jTable4.getValueAt(linhaSelecionada, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Excluir \"" + nomeComida + "\"?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            restaurante.removerItemCardapio(nomeComida);
            restaurante.getComidas().removeIf(c -> c.getNome().equals(nomeComida));
            carregarTabelas();
        }
    }

    private void bebidasIncluirButtonActionPerformed(java.awt.event.ActionEvent evt) {
        // Assume CadastroBebida existe
        carregarTabelas();
    }

    private void bebidasExcluirButtonActionPerformed(java.awt.event.ActionEvent evt) {
        int linhaSelecionada = jTable2.getSelectedRow();
        if (linhaSelecionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma bebida!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nomeBebida = jTable2.getValueAt(linhaSelecionada, 0).toString();
        if (JOptionPane.showConfirmDialog(this, "Excluir \"" + nomeBebida + "\"?", "Confirmar", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            restaurante.removerItemCardapio(nomeBebida);
            restaurante.getBebidas().removeIf(b -> b.getNome().equals(nomeBebida));
            carregarTabelas();
        }
    }

    private void formComponentResized(java.awt.event.ComponentEvent evt) {
        ajustarFundo();
        if (lblLogo != null) {
            int x = (getContentPane().getWidth() - lblLogo.getWidth()) / 2;
            lblLogo.setLocation(x, 2);
            getContentPane().setComponentZOrder(lblLogo, 0);
        }
    }

    private void ajustarFundo() {
        if (lblFundo == null) return;
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/default.png");
        int larguraP = getContentPane().getWidth();
        int alturaP = getContentPane().getHeight();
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
    private javax.swing.JLabel Titulo;
    private javax.swing.JButton bebidasExcluirButton;
    private javax.swing.JButton bebidasIncluirButton;
    private javax.swing.JButton comidasExcluirButton;
    private javax.swing.JButton comidasIncluirButton;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable4;
    private javax.swing.JLabel lbBebidas;
    private javax.swing.JLabel lbComidas;
    private javax.swing.JScrollPane tabelaBebidas;
    private javax.swing.JScrollPane tabelaComidas;
    // End of variables declaration//GEN-END:variables
}