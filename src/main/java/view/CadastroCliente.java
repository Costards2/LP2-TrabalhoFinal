package view;

import java.awt.Image;
import javax.swing.ImageIcon;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.JLabel;

/**
 * @author napol
 */
public class CadastroCliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadastroCliente.class.getName());
    
    public CadastroCliente() {
        initComponents();
        
        this.setSize(1324, 824);              
        this.setResizable(false);            
        this.setLocationRelativeTo(null);
        
        ajustarFundo();
        criarLogo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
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
        lblFundo = new javax.swing.JLabel();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(400, 304));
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
        titulo.setBounds(100, 80, 197, 33);

        txtNome.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txtNome.addActionListener(this::txtNomeActionPerformed);
        getContentPane().add(txtNome);
        txtNome.setBounds(140, 120, 173, 21);

        titulo1.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        titulo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo1.setText("Nome:");
        titulo1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(titulo1);
        titulo1.setBounds(90, 120, 50, 26);

        txtCpf.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txtCpf.addActionListener(this::txtCpfActionPerformed);
        getContentPane().add(txtCpf);
        txtCpf.setBounds(130, 160, 180, 21);

        titulo2.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        titulo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo2.setText("CPF:");
        titulo2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(titulo2);
        titulo2.setBounds(90, 160, 40, 26);

        txtEmail.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        txtEmail.addActionListener(this::txtEmailActionPerformed);
        getContentPane().add(txtEmail);
        txtEmail.setBounds(140, 200, 170, 21);

        titulo3.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        titulo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo3.setText("Email:");
        titulo3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        getContentPane().add(titulo3);
        titulo3.setBounds(90, 200, 52, 26);

        btSalvar.setBackground(new java.awt.Color(51, 51, 51));
        btSalvar.setText("Salvar");
        btSalvar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btSalvar.addActionListener(this::btSalvarActionPerformed);
        getContentPane().add(btSalvar);
        btSalvar.setBounds(162, 245, 72, 24);
        getContentPane().add(lblFundo);
        lblFundo.setBounds(0, 0, 400, 320);

        pack();
    }// </editor-fold>                          

    private void txtNomeActionPerformed(java.awt.event.ActionEvent evt) {                                        
    }                                       

    private void txtCpfActionPerformed(java.awt.event.ActionEvent evt) {                                       
    }                                      

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {                                         
    }                                        

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                         
    }                                        

    private void formComponentResized(java.awt.event.ComponentEvent evt) {                                      
        ajustarFundo();
        
        if (lblLogo != null) {
            int largura = lblLogo.getWidth();
            int altura = lblLogo.getHeight();
            int x = (getContentPane().getWidth() - largura) / 2;
            int y = 2;

            lblLogo.setBounds(x, y, largura, altura);
            getContentPane().setComponentZOrder(lblLogo, 0);
        }
    }                                     
 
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
    
    private void criarLogo() {
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/logo_sembck.png");

        int larguraOriginal = referencia.getIconWidth();
        int alturaOriginal = referencia.getIconHeight();

        int larguraDesejada = 120;
        int alturaDesejada = (alturaOriginal * larguraDesejada) / larguraOriginal;

        BufferedImage original = new BufferedImage(
            larguraOriginal,
            alturaOriginal,
            BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D gOriginal = original.createGraphics();
        gOriginal.drawImage(referencia.getImage(), 0, 0, null);
        gOriginal.dispose();

        BufferedImage redimensionada = new BufferedImage(
            larguraDesejada,
            alturaDesejada,
            BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D g2 = redimensionada.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.drawImage(original, 0, 0, larguraDesejada, alturaDesejada, null);
        g2.dispose();

        if (lblLogo == null) {
            lblLogo = new JLabel();
            lblLogo.setOpaque(false);
            getContentPane().add(lblLogo);
        }

        lblLogo.setIcon(new ImageIcon(redimensionada));

        int x = (getContentPane().getWidth() - larguraDesejada) / 2;
        int y = 2;
        lblLogo.setBounds(x, y, larguraDesejada, alturaDesejada);

        getContentPane().setComponentZOrder(lblLogo, 0);
        getContentPane().repaint();
    }    

    private javax.swing.JLabel lblLogo;
    // Variables declaration - do not modify                     
    private javax.swing.JButton btSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblFundo;
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel titulo1;
    private javax.swing.JLabel titulo2;
    private javax.swing.JLabel titulo3;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    // End of variables declaration                   
}
