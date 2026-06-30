package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import model.Gerente;
import model.Restaurante;

/**
 * Tela responsável por realizar o cadastro de um novo Gerente no sistema.
 * @author Costard
 */
public class CadastroGerente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadastroGerente.class.getName());
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblFundo;
    private Restaurante restaurante;

    public CadastroGerente(Restaurante restaurante) {
        initComponents();
        
        this.setSize(1324, 824);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null);
        
        this.restaurante = restaurante;
        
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

        jLabel1 = new javax.swing.JLabel();
        btSalvar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtCpf = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtSenha = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tw Cen MT", 1, 24));
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Cadastrar Gerente");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(550, 150, 200, 30);

        btSalvar.setText("Salvar");
        btSalvar.addActionListener(this::btSalvarActionPerformed);
        getContentPane().add(btSalvar);
        btSalvar.setBounds(600, 400, 100, 30);

        jLabel5.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Nome:");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(450, 220, 50, 20);
        getContentPane().add(txtNome);
        txtNome.setBounds(550, 220, 250, 30);

        getContentPane().add(txtCpf);
        txtCpf.setBounds(550, 260, 250, 30);

        jLabel6.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("CPF:");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(450, 260, 50, 20);
        getContentPane().add(txtEmail);
        txtEmail.setBounds(550, 300, 250, 30);

        jLabel7.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Email:");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(450, 300, 50, 20);
        getContentPane().add(txtSenha);
        txtSenha.setBounds(550, 340, 250, 30);

        jLabel8.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Senha:");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(450, 340, 50, 20);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String nome = txtNome.getText().trim();
        String cpf = txtCpf.getText().trim();
        String email = txtEmail.getText().trim();
        String senha = txtSenha.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos os campos devem ser preenchidos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (restaurante == null) {
            JOptionPane.showMessageDialog(this, "Instância do restaurante inválida.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Gerente novoGerente = new Gerente(nome, cpf, email, senha);
        restaurante.setGerente(novoGerente);

        JOptionPane.showMessageDialog(this, "Gerente cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        this.dispose(); 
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
    private javax.swing.JButton btSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtSenha;
    // End of variables declaration//GEN-END:variables
}