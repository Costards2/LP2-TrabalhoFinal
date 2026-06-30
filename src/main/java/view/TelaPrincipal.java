package view;

import java.awt.Image;
import javax.swing.ImageIcon;

/**
 * @author napol
 */
public class TelaPrincipal extends javax.swing.JFrame {

    private model.Cozinha cozinhaCentral;
    private model.Gerente gerenteSistema;
    private model.Restaurante sistemaRestaurante;

    public TelaPrincipal() {
        initComponents();
        
        // Configurações da janela
        this.setSize(900, 600);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        
        // Inicialização do sistema
        cozinhaCentral = new model.Cozinha();
        gerenteSistema = new model.Gerente("Admin", "000.000.000-00", "admin@restaurante.com", "123");
        sistemaRestaurante = new model.Restaurante(gerenteSistema, cozinhaCentral);
        
        // Inicializa o fundo
        ajustarFundo();
    }

    public model.Restaurante getSistemaRestaurante() {
        return this.sistemaRestaurante;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        desktopPane = new javax.swing.JDesktopPane();
        lblFundo = new javax.swing.JLabel();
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
        desktopPane.setLayout(null);
        desktopPane.add(lblFundo);
        lblFundo.setBounds(0, 0, 400, 300);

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
        btMeusPedidos.addActionListener(this::btMeusPedidosActionPerformed);
        helpMenu.add(btMeusPedidos);
        menuBar.add(helpMenu);

        jMenu1.setText("Cozinha");
        btPedidosAbertos.setText("Pedidos Abertos");
        btPedidosAbertos.addActionListener(this::btPedidosAbertosActionPerformed);
        jMenu1.add(btPedidosAbertos);
        btFecharPedido.setText("Fechar Pedido");
        btFecharPedido.addActionListener(this::btFecharPedidoActionPerformed);
        jMenu1.add(btFecharPedido);
        menuBar.add(jMenu1);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(desktopPane));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(desktopPane));

        pack();
    }// </editor-fold>                        

    private void btCadastroClienteActionPerformed(java.awt.event.ActionEvent evt) {
        new CadastroCliente().setVisible(true);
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

    private void btFecharContaActionPerformed(java.awt.event.ActionEvent evt) {
        new Pagamento().setVisible(true);
    }

    private void btCardapioActionPerformed(java.awt.event.ActionEvent evt) {
        new ViewCardapio(this.sistemaRestaurante).setVisible(true);
    }

    private void btMeusPedidosActionPerformed(java.awt.event.ActionEvent evt) {}
    private void btPedidosAbertosActionPerformed(java.awt.event.ActionEvent evt) {}
    private void btFecharPedidoActionPerformed(java.awt.event.ActionEvent evt) {}

    private void desktopPaneComponentResized(java.awt.event.ComponentEvent evt) {
        ajustarFundo();
    }

    private void ajustarFundo() {
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/background.png");
        int larguraPainel = desktopPane.getWidth();
        int alturaPainel = desktopPane.getHeight();

        if (larguraPainel > 0 && alturaPainel > 0) {
            Image fundoRedimensionado = referencia.getImage().getScaledInstance(larguraPainel, alturaPainel, Image.SCALE_SMOOTH);
            lblFundo.setIcon(new ImageIcon(fundoRedimensionado));
            lblFundo.setBounds(0, 0, larguraPainel, alturaPainel);
            // Garante que o fundo fique sempre atrás dos outros componentes
            desktopPane.setComponentZOrder(lblFundo, desktopPane.getComponentCount() - 1);
        }
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(TelaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }

    // Variables declaration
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
    private javax.swing.JLabel lblFundo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuCadastro;
    private javax.swing.JMenu menuPagar;
    // End of variables declaration
}