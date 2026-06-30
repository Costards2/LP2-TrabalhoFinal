package view;

import java.awt.Image;
import javax.swing.ImageIcon;

/**
 * @author Costard
 */
public class Principal extends javax.swing.JFrame {

    private model.Cozinha cozinhaCentral;
    private model.Gerente gerenteSistema;
    private model.Restaurante sistemaRestaurante;

    public Principal() {
        initComponents();
        
        this.setSize(1324, 824);              
        this.setResizable(false);            
        this.setLocationRelativeTo(null);    
        
        ImageIcon icon = new ImageIcon("src/main/java/view/Images/background.png");
        lblFundo.setIcon(icon);
        
        cozinhaCentral = new model.Cozinha();
        gerenteSistema = new model.Gerente("Admin", "000.000.000-00", "admin@restaurante.com", "123");
        sistemaRestaurante = new model.Restaurante(gerenteSistema, cozinhaCentral);
    }

    public model.Restaurante getSistemaRestaurante() {
        return this.sistemaRestaurante;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jRadioButtonMenuItem1 = new javax.swing.JRadioButtonMenuItem();
        desktopPane = new javax.swing.JDesktopPane();
        lblFundo = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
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

        jRadioButtonMenuItem1.setSelected(true);
        jRadioButtonMenuItem1.setText("jRadioButtonMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        desktopPane.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                desktopPaneComponentResized(evt);
            }
        });
        desktopPane.add(lblFundo);
        lblFundo.setBounds(0, 0, 400, 280);

        jButton1.setText("jButton1");

        menuCadastro.setMnemonic('f');
        menuCadastro.setText("Cadastro");

        btCadastroCliente.setMnemonic('o');
        btCadastroCliente.setText("Cliente");
        btCadastroCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCadastroClienteActionPerformed(evt);
            }
        });
        menuCadastro.add(btCadastroCliente);

        btCadastroComida.setMnemonic('s');
        btCadastroComida.setText("Comida");
        btCadastroComida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCadastroComidaActionPerformed(evt);
            }
        });
        menuCadastro.add(btCadastroComida);

        btCadastroBebida.setMnemonic('a');
        btCadastroBebida.setText("Bebida");
        btCadastroBebida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCadastroBebidaActionPerformed(evt);
            }
        });
        menuCadastro.add(btCadastroBebida);

        btCadastroGerente.setMnemonic('x');
        btCadastroGerente.setText("Gerente");
        btCadastroGerente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCadastroGerenteActionPerformed(evt);
            }
        });
        menuCadastro.add(btCadastroGerente);

        menuBar.add(menuCadastro);

        menuPagar.setMnemonic('e');
        menuPagar.setText("Pagamento");
        menuPagar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuPagarActionPerformed(evt);
            }
        });

        btFecharConta.setMnemonic('t');
        btFecharConta.setText("Fechar conta");
        btFecharConta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btFecharContaActionPerformed(evt);
            }
        });
        menuPagar.add(btFecharConta);

        menuBar.add(menuPagar);

        helpMenu.setMnemonic('h');
        helpMenu.setText("Ver");

        btCardapio.setMnemonic('c');
        btCardapio.setText("Cardápio");
        btCardapio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btCardapioActionPerformed(evt);
            }
        });
        helpMenu.add(btCardapio);

        btMeusPedidos.setText("Meus Pedidos");
        btMeusPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btMeusPedidosActionPerformed(evt);
            }
        });
        helpMenu.add(btMeusPedidos);

        menuBar.add(helpMenu);

        jMenu1.setText("Cozinha");

        btPedidosAbertos.setText("Pedidos Abertos");
        btPedidosAbertos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btPedidosAbertosActionPerformed(evt);
            }
        });
        jMenu1.add(btPedidosAbertos);

        btFecharPedido.setText("Fechar Pedido");
        btFecharPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btFecharPedidoActionPerformed(evt);
            }
        });
        jMenu1.add(btFecharPedido);

        menuBar.add(jMenu1);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(desktopPane, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(desktopPane, javax.swing.GroupLayout.DEFAULT_SIZE, 279, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btCadastroClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCadastroClienteActionPerformed
        CadastroCliente tela1 = new CadastroCliente(); 
        tela1.setVisible(true);
    }//GEN-LAST:event_btCadastroClienteActionPerformed

    private void btCadastroComidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCadastroComidaActionPerformed
        CadastroComida tela2 = new CadastroComida(this.sistemaRestaurante);
        tela2.setVisible(true);
    }//GEN-LAST:event_btCadastroComidaActionPerformed

    private void btCadastroBebidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCadastroBebidaActionPerformed
        CadastroBebida tela3 = new CadastroBebida(this.sistemaRestaurante);
        tela3.setVisible(true);
    }//GEN-LAST:event_btCadastroBebidaActionPerformed

    private void btCadastroGerenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCadastroGerenteActionPerformed
        CadastroGerente tela4 = new CadastroGerente(this.sistemaRestaurante);
        tela4.setVisible(true);
    }//GEN-LAST:event_btCadastroGerenteActionPerformed

    private void btFecharContaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btFecharContaActionPerformed
        // Injetando a instância do restaurante para a tela de pagamento
        //Pagamento tela5 = new Pagamento(this.sistemaRestaurante);
        //tela5.setVisible(true); 
    }//GEN-LAST:event_btFecharContaActionPerformed

    private void btCardapioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btCardapioActionPerformed
        ViewCardapio telaCardapio = new ViewCardapio(this.sistemaRestaurante);
        telaCardapio.setVisible(true);
    }//GEN-LAST:event_btCardapioActionPerformed

    private void menuPagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPagarActionPerformed
    }//GEN-LAST:event_menuPagarActionPerformed

    private void btMeusPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btMeusPedidosActionPerformed
    }//GEN-LAST:event_btMeusPedidosActionPerformed

    private void btPedidosAbertosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btPedidosAbertosActionPerformed
    }//GEN-LAST:event_btPedidosAbertosActionPerformed

    private void btFecharPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btFecharPedidoActionPerformed
    }//GEN-LAST:event_btFecharPedidoActionPerformed

    private void desktopPaneComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_desktopPaneComponentResized
        ImageIcon referencia = new ImageIcon("src/main/java/view/Images/background.png");
        lblFundo.setBounds(0, 0, desktopPane.getWidth(), desktopPane.getHeight());

        int larguraOriginal = referencia.getIconWidth();
        int alturaOriginal = referencia.getIconHeight();
        int larguraPainel = desktopPane.getWidth();
        int alturaPainel = desktopPane.getHeight();

        if (larguraPainel > 0 && alturaPainel > 0) {
            double proporcao = Math.max((double) larguraPainel / larguraOriginal, (double) alturaPainel / alturaOriginal);

            int novaLargura = (int) (larguraOriginal * proporcao);
            int novaAltura = (int) (alturaOriginal * proporcao);

            Image fundoRedimensionado = referencia.getImage().getScaledInstance(
                novaLargura, 
                novaAltura, 
                Image.SCALE_SMOOTH
            );

            lblFundo.setIcon(new ImageIcon(fundoRedimensionado));
            lblFundo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            lblFundo.setVerticalAlignment(javax.swing.SwingConstants.CENTER);
        }
    }//GEN-LAST:event_desktopPaneComponentResized

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Principal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
    private javax.swing.JButton jButton1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem1;
    private javax.swing.JLabel lblFundo;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuCadastro;
    private javax.swing.JMenu menuPagar;
    // End of variables declaration//GEN-END:variables
}
