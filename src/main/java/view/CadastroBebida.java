package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import model.Restaurante;
import model.ItemBebida;

/**
 * @author napol
 */
public class CadastroBebida extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadastroBebida.class.getName());
    private Restaurante restaurante;
    
    public CadastroBebida(Restaurante restaurante) {
        initComponents();
        
        this.setResizable(false);
        this.setLocationRelativeTo(null);    
        
        this.restaurante = restaurante;
        
        criarLogo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtFornecedor = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btSalvar = new javax.swing.JButton();
        txtPreco = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(700, 400));
        setMinimumSize(new java.awt.Dimension(700, 400));
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tw Cen MT", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Cadastrar Bebida");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(260, 90, 174, 27);

        jLabel2.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        jLabel2.setText("Nome:");
        jLabel2.setAlignmentY(0.0F);
        getContentPane().add(jLabel2);
        jLabel2.setBounds(190, 140, 50, 16);

        txtNome.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txtNome.addActionListener(this::txtNomeActionPerformed);
        getContentPane().add(txtNome);
        txtNome.setBounds(250, 140, 250, 20);

        jLabel3.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        jLabel3.setText("Preço:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(190, 190, 50, 16);

        txtFornecedor.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txtFornecedor.addActionListener(this::txtFornecedorActionPerformed);
        getContentPane().add(txtFornecedor);
        txtFornecedor.setBounds(190, 250, 310, 50);

        jLabel4.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        jLabel4.setText("Fornecedor: ");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(190, 230, 90, 16);

        btSalvar.setBackground(new java.awt.Color(102, 102, 102));
        btSalvar.setText("Salvar");
        btSalvar.addActionListener(this::btSalvarActionPerformed);
        getContentPane().add(btSalvar);
        btSalvar.setBounds(300, 320, 90, 30);

        txtPreco.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txtPreco.addActionListener(this::txtPrecoActionPerformed);
        getContentPane().add(txtPreco);
        txtPreco.setBounds(250, 190, 250, 20);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeActionPerformed
    }//GEN-LAST:event_txtNomeActionPerformed

    private void txtFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFornecedorActionPerformed
    }//GEN-LAST:event_txtFornecedorActionPerformed

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSalvarActionPerformed
         try {
            String nomeDigitado = txtNome.getText();
            String precoTexto = txtPreco.getText().replace(",", "."); 
            String fornecedor = txtFornecedor.getText();

            if (nomeDigitado.trim().isEmpty() || precoTexto.trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Por favor, preencha o nome e o preço.");
                return;
            }

            float precoDigitado = Float.parseFloat(precoTexto);

            ItemBebida bebida = new ItemBebida(nomeDigitado, precoDigitado, fornecedor);

            if (this.restaurante != null) {
                this.restaurante.cadastrarItemBebida(bebida);
                javax.swing.JOptionPane.showMessageDialog(this, "Bebida cadastrada no cardápio com sucesso!");
                
                txtNome.setText("");
                txtPreco.setText("");
                txtFornecedor.setText("");
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Erro técnico: A referência da Tela Principal não foi definida.", "Erro", javax.swing.JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Erro: O preço deve ser um número válido.", "Erro de Formato", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btSalvarActionPerformed

    private void txtPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecoActionPerformed
    }//GEN-LAST:event_txtPrecoActionPerformed

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized
        
    }//GEN-LAST:event_formComponentResized
    
    private void criarLogo() {
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/logo_sembck.png");
        int larguraOriginal = referencia.getIconWidth();
        int alturaOriginal = referencia.getIconHeight();
        if (larguraOriginal <= 0) return;

        int larguraDesejada = 120;
        int alturaDesejada = (alturaOriginal * larguraDesejada) / larguraOriginal;

        BufferedImage redimensionada = new BufferedImage(larguraDesejada, alturaDesejada, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = redimensionada.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.drawImage(referencia.getImage(), 0, 0, larguraDesejada, alturaDesejada, null);
        g2.dispose();

        if (lblLogo == null) {
            lblLogo = new JLabel();
            lblLogo.setOpaque(false);
            getContentPane().add(lblLogo);
        }
        lblLogo.setIcon(new ImageIcon(redimensionada));
        lblLogo.setBounds((getContentPane().getWidth() - larguraDesejada) / 2, 2, larguraDesejada, alturaDesejada);
        getContentPane().setComponentZOrder(lblLogo, 0);
    }
    
    
    private javax.swing.JLabel lblLogo;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txtFornecedor;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables
}
