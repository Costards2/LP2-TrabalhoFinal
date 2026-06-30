package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * Tela de cadastro de clientes do sistema de restaurante.
 * @author Costard
 */
public class CadastroCliente extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadastroCliente.class.getName());
    private javax.swing.JLabel lblLogo;
    private model.Restaurante restaurante;
    
    public CadastroCliente(model.Restaurante restaurante) {
        this.restaurante = restaurante;
        initComponents();
        
        // Configurações de janela
        this.setSize(1324, 824);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null);
        
        // Configuração visual
        ajustarFundo();
        criarLogo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titulo = new javax.swing.JLabel();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblCpf = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        btSalvar = new javax.swing.JButton();
        lblFundo = new javax.swing.JLabel();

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
        getContentPane().add(titulo);
        titulo.setBounds(100, 80, 200, 33);

        lblNome.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        lblNome.setText("Nome:");
        getContentPane().add(lblNome);
        lblNome.setBounds(90, 120, 50, 26);
        getContentPane().add(txtNome);
        txtNome.setBounds(140, 120, 173, 21);

        lblCpf.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        lblCpf.setText("CPF:");
        getContentPane().add(lblCpf);
        lblCpf.setBounds(90, 160, 40, 26);
        getContentPane().add(txtCpf);
        txtCpf.setBounds(130, 160, 180, 21);

        lblEmail.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        lblEmail.setText("Email:");
        getContentPane().add(lblEmail);
        lblEmail.setBounds(90, 200, 52, 26);
        getContentPane().add(txtEmail);
        txtEmail.setBounds(140, 200, 170, 21);

        btSalvar.setBackground(new java.awt.Color(51, 51, 51));
        btSalvar.setForeground(new java.awt.Color(255, 255, 255));
        btSalvar.setText("Salvar");
        btSalvar.addActionListener(this::btSalvarActionPerformed);
        getContentPane().add(btSalvar);
        btSalvar.setBounds(160, 250, 80, 30);
        getContentPane().add(lblFundo);
        lblFundo.setBounds(0, 0, 400, 320);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String nome = txtNome.getText().trim();
        String cpf = txtCpf.getText().trim();
        String email = txtEmail.getText().trim();

        if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (this.restaurante != null) {
            model.Cliente novoCliente = new model.Cliente(nome, cpf, email);
            this.restaurante.adicionarCliente(novoCliente);
            
            JOptionPane.showMessageDialog(this, "Cliente " + nome + " cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            
            // Limpa os campos após salvar
            txtNome.setText("");
            txtCpf.setText("");
            txtEmail.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Erro: Sistema não está conectado.", "Erro", JOptionPane.ERROR_MESSAGE);
        }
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
            // Calcula escala para preencher o painel
            double proporcao = Math.max((double) larguraPainel / larguraOriginal, (double) alturaPainel / alturaOriginal);
            int novaLargura = (int) (larguraOriginal * proporcao);
            int novaAltura = (int) (alturaOriginal * proporcao);

            Image fundoRedimensionado = referencia.getImage().getScaledInstance(novaLargura, novaAltura, Image.SCALE_SMOOTH);
            lblFundo.setIcon(new ImageIcon(fundoRedimensionado));
            lblFundo.setBounds(0, 0, larguraPainel, alturaPainel);
            getContentPane().setComponentZOrder(lblFundo, getContentPane().getComponentCount() - 1);
        }
    }
    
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
    private javax.swing.JLabel lblCpf;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFundo;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel titulo;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    // End of variables declaration//GEN-END:variables
}