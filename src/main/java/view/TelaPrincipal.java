package view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JDesktopPane;

/**
 * Tela principal do sistema, centralizando o controle do Restaurante.
 */
public class TelaPrincipal extends javax.swing.JFrame {
    
    private model.Cozinha cozinhaCentral;
    private model.Gerente gerenteSistema;
    private model.Restaurante sistemaRestaurante;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblFundo;

    public TelaPrincipal() {
        initComponents();
        
        this.setSize(1324, 824);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null);   
        
        cozinhaCentral = new model.Cozinha();
        gerenteSistema = new model.Gerente("Admin", "000.000.000-00", "admin@restaurante.com", "123");
        sistemaRestaurante = new model.Restaurante(gerenteSistema, cozinhaCentral);
        
        setupBackgroundAndLogo();
    }

    private void setupBackgroundAndLogo() {
        lblFundo = new javax.swing.JLabel();
        desktopPane.add(lblFundo);
        ajustarFundo();
        criarLogo();
    }

    public model.Restaurante getSistemaRestaurante() {
        return this.sistemaRestaurante;
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        desktopPane = new javax.swing.JDesktopPane();
        menuBar = new javax.swing.JMenuBar();
        menuCadastro = new javax.swing.JMenu();
        btCadastroCliente = new javax.swing.JMenuItem();
        btCadastroComida = new javax.swing.JMenuItem();
        btCadastroBebida = new javax.swing.JMenuItem();
        btCadastroGerente = new javax.swing.JMenuItem();
        menuPagar = new javax.swing.JMenu();
        btFecharConta = new javax.swing.JMenuItem();
        helpMenu = new javax.swing.JMenu();
        btCardapio = new javax.swing.JMenuItem();
        btMeusPedidos = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        btPedidosAbertos = new javax.swing.JMenuItem();
        btFecharPedido = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        desktopPane.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                desktopPaneComponentResized(evt);
            }
        });
        
        menuCadastro.setText("Cadastro");
        btCadastroCliente.setText("Cliente");
        btCadastroCliente.addActionListener(this::btCadastroClienteActionPerformed);
        menuCadastro.add(btCadastroCliente);
        
        btCadastroComida.setText("Comida");
        btCadastroComida.addActionListener(this::btCadastroComidaActionPerformed);
        menuCadastro.add(btCadastroComida);
        
        btCadastroBebida.setText("Bebida");
        btCadastroBebida.addActionListener(this::btCadastroBebidaActionPerformed);
        menuCadastro.add(btCadastroBebida);
        
        btCadastroGerente.setText("Gerente");
        btCadastroGerente.addActionListener(this::btCadastroGerenteActionPerformed);
        menuCadastro.add(btCadastroGerente);
        menuBar.add(menuCadastro);

        menuPagar.setText("Pagamento");
        btFecharConta.setText("Fechar conta");
        btFecharConta.addActionListener(this::btFecharContaActionPerformed);
        menuPagar.add(btFecharConta);
        menuBar.add(menuPagar);

        helpMenu.setText("Ver");
        btCardapio.setText("Cardápio");
        btCardapio.addActionListener(this::btCardapioActionPerformed);
        helpMenu.add(btCardapio);
        
        btMeusPedidos.setText("Meus Pedidos");
        helpMenu.add(btMeusPedidos);
        menuBar.add(helpMenu);

        jMenu1.setText("Cozinha");
        btPedidosAbertos.setText("Pedidos Abertos");
        jMenu1.add(btPedidosAbertos);
        btFecharPedido.setText("Fechar Pedido");
        jMenu1.add(btFecharPedido);
        menuBar.add(jMenu1);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(desktopPane));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(desktopPane));

        pack();
    }

    private void btCadastroClienteActionPerformed(java.awt.event.ActionEvent evt) {
        new CadastroCliente(this.sistemaRestaurante).setVisible(true);
    }

    private void btCadastroComidaActionPerformed(java.awt.event.ActionEvent evt) {
        new CadastroComida(this.sistemaRestaurante).setVisible(true);
    }

    private void btCadastroBebidaActionPerformed(java.awt.event.ActionEvent evt) {
        new CadastroBebida(this.sistemaRestaurante).setVisible(true);
    }

    private void btCadastroGerenteActionPerformed(java.awt.event.ActionEvent evt) {
        new CadastroGerente(this.sistemaRestaurante).setVisible(true);
    }

    private void btFecharContaActionPerformed(java.awt.event.ActionEvent evt) {}
    
    private void btCardapioActionPerformed(java.awt.event.ActionEvent evt) {
        new ViewCardapio(this.sistemaRestaurante).setVisible(true);
    }

    private void desktopPaneComponentResized(java.awt.event.ComponentEvent evt) {
        ajustarFundo();
        if (lblLogo != null) {
            int x = (desktopPane.getWidth() - lblLogo.getWidth()) / 2;
            lblLogo.setLocation(x, 2);
            desktopPane.setComponentZOrder(lblLogo, 0);
        }
    }

    private void ajustarFundo() {
        if (lblFundo == null) return;
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/background.png");
        int larguraPainel = desktopPane.getWidth();
        int alturaPainel = desktopPane.getHeight();

        if (larguraPainel > 0 && alturaPainel > 0) {
            Image fundoRedimensionado = referencia.getImage().getScaledInstance(larguraPainel, alturaPainel, Image.SCALE_SMOOTH);
            lblFundo.setIcon(new ImageIcon(fundoRedimensionado));
            lblFundo.setBounds(0, 0, larguraPainel, alturaPainel);
            desktopPane.setComponentZOrder(lblFundo, desktopPane.getComponentCount() - 1);
        }
    }
    
    private void criarLogo() {
        ImageIcon ref = new ImageIcon("src/main/java/view/Images/logo_sembck.png");
        if (ref.getIconWidth() <= 0) return;

        int w = 180;
        int h = (ref.getIconHeight() * w) / ref.getIconWidth();
        
        BufferedImage bi = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = bi.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        g.drawImage(ref.getImage(), 0, 0, w, h, null);
        g.dispose();
        
        lblLogo = new JLabel(new ImageIcon(bi));
        lblLogo.setBounds((desktopPane.getWidth() - w) / 2, 2, w, h);
        desktopPane.add(lblLogo);
        desktopPane.setComponentZOrder(lblLogo, 0);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }

    private javax.swing.JMenuItem btCadastroBebida;
    private javax.swing.JMenuItem btCadastroCliente;
    private javax.swing.JMenuItem btCadastroComida;
    private javax.swing.JMenuItem btCadastroGerente;
    private javax.swing.JMenuItem btCardapio;
    private javax.swing.JMenuItem btFecharConta;
    private javax.swing.JMenuItem btFecharPedido;
    private javax.swing.JMenuItem btMeusPedidos;
    private javax.swing.JMenuItem btPedidosAbertos;
    private javax.swing.JDesktopPane desktopPane;
    private javax.swing.JMenu helpMenu;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuCadastro;
    private javax.swing.JMenu menuPagar;
}