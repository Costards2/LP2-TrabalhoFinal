package view;


import javax.swing.ImageIcon;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import javax.swing.JLabel;

/**
 * @author napol
 */
public class CadastroCliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadastroCliente.class.getName());
    private javax.swing.JLabel lblLogo;
    
    public CadastroCliente() {
        initComponents();
                 
        this.setResizable(false);           
        this.setLocationRelativeTo(null);
        
        criarLogo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        titulo = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        titulo1 = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        titulo2 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        titulo3 = new javax.swing.JLabel();
        btSalvar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(700, 400));
        setMinimumSize(new java.awt.Dimension(700, 400));
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(null);

        titulo.setFont(new java.awt.Font("Tw Cen MT", 1, 24)); // NOI18N
        titulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo.setText("Cadastro do Cliente");
        titulo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(titulo);
        titulo.setBounds(250, 90, 197, 27);

        txtNome.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txtNome.addActionListener(this::txtNomeActionPerformed);
        getContentPane().add(txtNome);
        txtNome.setBounds(260, 140, 230, 20);

        titulo1.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        titulo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo1.setText("Nome:");
        titulo1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(titulo1);
        titulo1.setBounds(180, 140, 50, 21);

        txtCpf.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txtCpf.addActionListener(this::txtCpfActionPerformed);
        getContentPane().add(txtCpf);
        txtCpf.setBounds(260, 200, 230, 21);

        titulo2.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        titulo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo2.setText("CPF:");
        titulo2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(titulo2);
        titulo2.setBounds(180, 200, 40, 21);

        txtEmail.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txtEmail.addActionListener(this::txtEmailActionPerformed);
        getContentPane().add(txtEmail);
        txtEmail.setBounds(260, 270, 230, 21);

        titulo3.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        titulo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo3.setText("Email:");
        titulo3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(titulo3);
        titulo3.setBounds(180, 270, 42, 21);

        btSalvar.setBackground(new java.awt.Color(51, 51, 51));
        btSalvar.setText("Salvar");
        btSalvar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btSalvar.addActionListener(this::btSalvarActionPerformed);
        getContentPane().add(btSalvar);
        btSalvar.setBounds(290, 330, 90, 30);
        getContentPane().add(jLabel2);
        jLabel2.setBounds(330, 50, 0, 0);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSalvarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btSalvarActionPerformed

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized

        if (lblLogo != null) {
            int largura = lblLogo.getWidth();
            int altura = lblLogo.getHeight();
            int x = (getContentPane().getWidth() - largura) / 2;
            int y = 2;
            lblLogo.setBounds(x, y, largura, altura);
            getContentPane().setComponentZOrder(lblLogo, 0);
        }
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel titulo1;
    private javax.swing.JLabel titulo2;
    private javax.swing.JLabel titulo3;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    // End of variables declaration//GEN-END:variables

    private void txtCpfActionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void txtEmailActionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void txtNomeActionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
