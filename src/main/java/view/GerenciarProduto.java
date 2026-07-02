package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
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

        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Liberation Sans", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Gerenciar Produto");

        jLabel3.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel3.setText("Bebidas");

        jButton1.setText("Incluir");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Excluir");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        jLabel4.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel4.setText("Comidas");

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

        jButton5.setText("Incluir");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jButton6.setText("Excluir");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 742, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton6)
                                    .addComponent(jButton5)
                                    .addComponent(jButton2)
                                    .addComponent(jButton1))))
                        .addGap(22, 22, 22))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(45, 45, 45)
                .addComponent(jLabel4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jButton1)
                        .addGap(31, 31, 31)
                        .addComponent(jButton2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(38, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton5)
                        .addGap(31, 31, 31)
                        .addComponent(jButton6)
                        .addGap(72, 72, 72))))
        );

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
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable2;
    private javax.swing.JTable jTable4;
    // End of variables declaration//GEN-END:variables

    private void jButton1ActionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void jButton2ActionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void jButton5ActionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void jButton6ActionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}