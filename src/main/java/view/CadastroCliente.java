package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import model.Cliente;
import model.Restaurante;

/**
 * Tela de cadastro de clientes.
 * @author napol
 */
public class CadastroCliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadastroCliente.class.getName());
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblFundo;
    private Restaurante restaurante;
    
    public CadastroCliente(Restaurante restaurante) {
        this.restaurante = restaurante;
        initComponents();
        
        this.setSize(700, 400); // Mantendo o tamanho solicitado
        this.setResizable(false);           
        this.setLocationRelativeTo(null);
        
        setupBackgroundAndLogo();
    }

    private void setupBackgroundAndLogo() {
        lblFundo = new javax.swing.JLabel();
        getContentPane().add(lblFundo);
        lblFundo.setBounds(0, 0, getWidth(), getHeight());
        
        ajustarFundo();
        criarLogo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titulo = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        titulo1 = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        titulo2 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        titulo3 = new javax.swing.JLabel();
        btSalvar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(700, 400));
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(null);

        titulo.setFont(new java.awt.Font("Tw Cen MT", 1, 24)); 
        titulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo.setText("Cadastro do Cliente");
        getContentPane().add(titulo);
        titulo.setBounds(250, 90, 197, 32);

        getContentPane().add(txtNome);
        txtNome.setBounds(260, 140, 230, 20);

        titulo1.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); 
        titulo1.setText("Nome:");
        getContentPane().add(titulo1);
        titulo1.setBounds(180, 140, 50, 24);

        getContentPane().add(txtCpf);
        txtCpf.setBounds(260, 200, 230, 21);

        titulo2.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); 
        titulo2.setText("CPF:");
        getContentPane().add(titulo2);
        titulo2.setBounds(180, 200, 40, 24);

        getContentPane().add(txtEmail);
        txtEmail.setBounds(260, 270, 230, 21);

        titulo3.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); 
        titulo3.setText("Email:");
        getContentPane().add(titulo3);
        titulo3.setBounds(180, 270, 49, 24);

        btSalvar.setBackground(new java.awt.Color(51, 51, 51));
        btSalvar.setForeground(new java.awt.Color(255, 255, 255));
        btSalvar.setText("Salvar");
        btSalvar.addActionListener(this::btSalvarActionPerformed);
        getContentPane().add(btSalvar);
        btSalvar.setBounds(290, 330, 90, 30);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String nome = txtNome.getText().trim();
        String cpf = txtCpf.getText().trim();
        String email = txtEmail.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (this.restaurante != null) {
            Cliente novoCliente = new Cliente(nome, cpf, email);
            restaurante.adicionarCliente(novoCliente);
            
            JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso!");
            
            // Limpa os campos
            txtNome.setText("");
            txtCpf.setText("");
            txtEmail.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Erro: Sistema não conectado.", "Erro", JOptionPane.ERROR_MESSAGE);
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
        int larguraOriginal = ref.getIconWidth();
        if (larguraOriginal <= 0) return;

        int w = 120;
        int h = (ref.getIconHeight() * w) / larguraOriginal;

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
    private javax.swing.JButton btSalvar;
    private javax.swing.JLabel titulo;
    private javax.swing.JLabel titulo1;
    private javax.swing.JLabel titulo2;
    private javax.swing.JLabel titulo3;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    // End of variables declaration//GEN-END:variables
}