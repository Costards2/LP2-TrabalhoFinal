package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import model.ItemComida;
import model.Restaurante;

/**
 * @author Costard
 */
public class CadastroComida extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadastroComida.class.getName());
    private javax.swing.JLabel lblLogo;
    private Restaurante restaurante; 

    public CadastroComida(Restaurante restaurante) {
        this.restaurante = restaurante; 
        initComponents();
        
        this.setSize(1324, 824);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null);   
        
        ajustarFundo();
        criarLogo();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        labelTitulo = new javax.swing.JLabel();
        labelNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        labelPreco = new javax.swing.JLabel();
        txtPreco = new javax.swing.JTextField();
        labelDescricao = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescricao = new javax.swing.JTextPane();
        btSalvar = new javax.swing.JButton();
        lblFundo = new javax.swing.JLabel();
        labelIngredientes = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtIngredientes = new javax.swing.JTextPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Comida");
        setMinimumSize(new java.awt.Dimension(424, 300));
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(null);

        labelTitulo.setFont(new java.awt.Font("Tw Cen MT", 1, 24));
        labelTitulo.setText("Cadastrar Comida");
        getContentPane().add(labelTitulo);
        labelTitulo.setBounds(110, 30, 182, 32);

        labelNome.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        labelNome.setText("Nome:");
        getContentPane().add(labelNome);
        labelNome.setBounds(80, 80, 40, 19);

        txtNome.setFont(new java.awt.Font("Segoe UI", 0, 10));
        getContentPane().add(txtNome);
        txtNome.setBounds(130, 80, 207, 20);

        labelPreco.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        labelPreco.setText("Preço:");
        getContentPane().add(labelPreco);
        labelPreco.setBounds(80, 120, 37, 19);

        txtPreco.setFont(new java.awt.Font("Segoe UI", 0, 10));
        txtPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPrecoActionPerformed(evt);
            }
        });
        getContentPane().add(txtPreco);
        txtPreco.setBounds(130, 120, 207, 20);

        labelDescricao.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        labelDescricao.setText("Descrição:");
        getContentPane().add(labelDescricao);
        labelDescricao.setBounds(80, 150, 75, 19);

        jScrollPane1.setViewportView(txtDescricao);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(80, 170, 110, 51);

        btSalvar.setText("Salvar");
        btSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btSalvarActionPerformed(evt);
            }
        });
        getContentPane().add(btSalvar);
        btSalvar.setBounds(170, 240, 72, 23);
        getContentPane().add(lblFundo);
        lblFundo.setBounds(0, 0, 400, 300);

        labelIngredientes.setFont(new java.awt.Font("Tw Cen MT", 0, 14));
        labelIngredientes.setText("Ingredientes:");
        getContentPane().add(labelIngredientes);
        labelIngredientes.setBounds(210, 150, 75, 19);

        jScrollPane2.setViewportView(txtIngredientes);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(210, 170, 120, 51);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btSalvarActionPerformed
        try {
            String nomeDigitado = txtNome.getText();
            String precoTexto = txtPreco.getText().replace(",", "."); 
            String descricaoDigitada = txtDescricao.getText();
            String ingredientesDigitados = txtIngredientes.getText();

            if (nomeDigitado.trim().isEmpty() || precoTexto.trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Por favor, preencha o nome e o preço.");
                return;
            }

            float precoDigitado = Float.parseFloat(precoTexto);
            ItemComida comida = new ItemComida(nomeDigitado, precoDigitado, "comida", descricaoDigitada, ingredientesDigitados);

            if (this.restaurante != null) {
                this.restaurante.cadastrarItemComida(comida);
                javax.swing.JOptionPane.showMessageDialog(this, "Comida cadastrada no cardápio com sucesso!");
                
                txtNome.setText("");
                txtPreco.setText("");
                txtDescricao.setText("");
                txtIngredientes.setText("");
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
        
        if (lblLogo != null) {
            int largura = lblLogo.getWidth();
            int altura = lblLogo.getHeight();
            int x = (getContentPane().getWidth() - largura) / 2;
            int y = 2;
            lblLogo.setBounds(x, y, largura, altura);
            getContentPane().setComponentZOrder(lblLogo, 0);
        }
    }//GEN-LAST:event_formComponentResized

    private void ajustarFundo() {
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/default.png");
        int larguraOriginal = referencia.getIconWidth();
        int alturaOriginal = referencia.getIconHeight();
        int larguraPainel = getContentPane().getWidth();
        int alturaPainel = getContentPane().getHeight();

        if (larguraPainel > 0 && alturaPainel > 0) {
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelDescricao;
    private javax.swing.JLabel labelIngredientes;
    private javax.swing.JLabel labelNome;
    private javax.swing.JLabel labelPreco;
    private javax.swing.JLabel labelTitulo;
    private javax.swing.JLabel lblFundo;
    private javax.swing.JTextPane txtDescricao;
    private javax.swing.JTextPane txtIngredientes;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables
}
