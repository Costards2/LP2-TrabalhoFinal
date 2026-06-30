package view;

import java.awt.Image;
import javax.swing.ImageIcon;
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
        
        this.setSize(800, 600);              
        this.setResizable(false);            
        this.setLocationRelativeTo(null);    
        
        ajustarFundo();
        this.restaurante = restaurante;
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
        lblFundo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(400, 300));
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
        jLabel1.setBounds(400, 50, 207, 33);

        jLabel2.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        jLabel2.setText("Nome:");
        jLabel2.setAlignmentY(0.0F);
        getContentPane().add(jLabel2);
        jLabel2.setBounds(180, 230, 50, 20);

        txtNome.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txtNome.addActionListener(this::txtNomeActionPerformed);
        getContentPane().add(txtNome);
        txtNome.setBounds(240, 210, 560, 60);

        jLabel3.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        jLabel3.setText("Preço:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(190, 350, 50, 20);

        txtFornecedor.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txtFornecedor.addActionListener(this::txtFornecedorActionPerformed);
        getContentPane().add(txtFornecedor);
        txtFornecedor.setBounds(240, 450, 560, 170);

        jLabel4.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        jLabel4.setText("Fornecedor: ");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(240, 430, 90, 20);

        btSalvar.setText("Salvar");
        btSalvar.addActionListener(this::btSalvarActionPerformed);
        getContentPane().add(btSalvar);
        btSalvar.setBounds(400, 680, 210, 60);

        txtPreco.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        txtPreco.addActionListener(this::txtPrecoActionPerformed);
        getContentPane().add(txtPreco);
        txtPreco.setBounds(240, 330, 560, 60);
        getContentPane().add(lblFundo);
        lblFundo.setBounds(0, 0, 1020, 770);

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
        ajustarFundo();
    }//GEN-LAST:event_formComponentResized

    private void ajustarFundo() {
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/default.png");

        int larguraOriginal = referencia.getIconWidth();
        int alturaOriginal = referencia.getIconHeight();

        int larguraPainel = getContentPane().getWidth();
        int alturaPainel = getContentPane().getHeight();

        if (larguraPainel > 0 && alturaPainel > 0) {
            double proporcao = Math.max(
                (double) larguraPainel / larguraOriginal,
                (double) alturaPainel / alturaOriginal
            );

            int novaLargura = (int) (larguraOriginal * proporcao);
            int novaAltura = (int) (alturaOriginal * proporcao);

            Image fundoRedimensionado = referencia.getImage().getScaledInstance(
                novaLargura,
                novaAltura,
                Image.SCALE_SMOOTH
            );

            lblFundo.setIcon(new ImageIcon(fundoRedimensionado));
            lblFundo.setBounds(0, 0, larguraPainel, alturaPainel);
            lblFundo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            lblFundo.setVerticalAlignment(javax.swing.SwingConstants.CENTER);

            getContentPane().setComponentZOrder(lblFundo, getContentPane().getComponentCount() - 1);
        }
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblFundo;
    private javax.swing.JTextField txtFornecedor;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables
}
