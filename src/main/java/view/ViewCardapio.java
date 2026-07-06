package view;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import model.Cliente;
import model.PedidoCliente;
import model.ItemCardapio;
import model.ItemComida;
import model.ItemBebida;
import model.ItemPedido;

/**
 * Tela de visualização do cardápio e realização de pedidos.
 * @author Costard
 */
public class ViewCardapio extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewCardapio.class.getName());
    
    private model.Restaurante restaurante;
    private double valorTotalPedido = 0.0;

    public ViewCardapio() {
        initComponents();
        configurarPropriedadesTabelas();
    }
    
    public ViewCardapio(model.Restaurante restaurante) {
        initComponents();
        this.restaurante = restaurante;
        
        this.setSize(1113, 735);            
        this.setResizable(false);           
        this.setLocationRelativeTo(null); 
        
        configurarPropriedadesTabelas();
        carregarDadosCardapio();
        carregarClientes();
    }

    private void configurarPropriedadesTabelas() {
        tabelaComidas.getTableHeader().setReorderingAllowed(false);
        jTable3.getTableHeader().setReorderingAllowed(false);
        jTable5.getTableHeader().setReorderingAllowed(false);
    }

    private void carregarDadosCardapio() {
        if (restaurante == null) return;

        DefaultTableModel modeloComidas = (DefaultTableModel) tabelaComidas.getModel();
        modeloComidas.setRowCount(0); 
        for (model.ItemComida comida : restaurante.getComidas()) {
            modeloComidas.addRow(new Object[]{
                comida.getNome(),
                comida.getDescricao(),
                comida.getIngredientes(),
                String.format("R$ %.2f", comida.getPreco())
            });
        }
        
        DefaultTableModel modeloBebidas = (DefaultTableModel) jTable3.getModel();
        modeloBebidas.setRowCount(0); 
        for (model.ItemBebida bebida : restaurante.getBebidas()) {
            modeloBebidas.addRow(new Object[]{
                bebida.getNome(),
                bebida.getFornecedor(),
                String.format("R$ %.2f", bebida.getPreco())
            });
        }
    }

    private void carregarClientes() {
        if (restaurante == null) return;
        
        javax.swing.DefaultComboBoxModel<Cliente> model = new javax.swing.DefaultComboBoxModel<>();
        for (Cliente c : restaurante.getClientesAtivos()) {
            model.addElement(c);
        }
        // Aplicando o modelo (usando raw type ou ignorando warning se a GUI gerar String genérico)
        cmbCliente.setModel((javax.swing.ComboBoxModel) model);
        
        // Renderizador para exibir apenas o nome no ComboBox
        cmbCliente.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Cliente) {
                    setText(((Cliente) value).getNome());
                }
                return this;
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaComidas = new javax.swing.JTable();
        tabelaBebidas = new javax.swing.JScrollPane();
        jTable3 = new javax.swing.JTable();
        spinQnt = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        buttonAdicionarItem = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTable4 = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        scrollCarrinho = new javax.swing.JScrollPane();
        jTable5 = new javax.swing.JTable();
        lblTotalPedido = new javax.swing.JLabel();
        buttonFazerPedido = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        cmbCliente = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(new java.awt.Dimension(1280, 720));
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Tw Cen MT", 1, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Cardápio");
        jLabel1.setToolTipText("");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(430, 20, 250, 47);

        jLabel4.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Bebidas");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(680, 60, 270, 40);

        jLabel5.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Comidas");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(150, 60, 260, 40);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        tabelaComidas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nome", "Descrição", "Ingredientes", "Preço"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabelaComidas);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(50, 100, 470, 180);

        jTable3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome", "Fornecedor", "Preço"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelaBebidas.setViewportView(jTable3);

        getContentPane().add(tabelaBebidas);
        tabelaBebidas.setBounds(580, 100, 470, 180);

        spinQnt.setModel(new javax.swing.SpinnerNumberModel(1, 1, 99, 1));
        getContentPane().add(spinQnt);
        spinQnt.setBounds(170, 300, 129, 22);

        jLabel2.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel2.setText("Cliente:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(580, 290, 70, 40);

        buttonAdicionarItem.setBackground(new java.awt.Color(51, 51, 51));
        buttonAdicionarItem.setFont(new java.awt.Font("Liberation Sans", 1, 15)); // NOI18N
        buttonAdicionarItem.setText("Adicionar ao pedido");
        buttonAdicionarItem.addActionListener(this::buttonAdicionarItemActionPerformed);
        getContentPane().add(buttonAdicionarItem);
        buttonAdicionarItem.setBounds(330, 300, 190, 30);

        jTable4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nome", "Descrição", "Ingredientes", "Preço"
            }
        ));
        jScrollPane5.setViewportView(jTable4);

        getContentPane().add(jScrollPane5);
        jScrollPane5.setBounds(0, 0, 0, 0);

        jLabel6.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel6.setText("Meu carrinho");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(0, 0, 0, 0);

        jLabel7.setFont(new java.awt.Font("Tw Cen MT", 0, 24)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Meu carrinho");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(400, 360, 290, 40);

        jTable5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Preço unitário", "Quantidade", "Preço total"
            }
        ));
        scrollCarrinho.setViewportView(jTable5);

        getContentPane().add(scrollCarrinho);
        scrollCarrinho.setBounds(260, 400, 600, 180);

        lblTotalPedido.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        lblTotalPedido.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotalPedido.setText("Total: R$ 0,00");
        getContentPane().add(lblTotalPedido);
        lblTotalPedido.setBounds(340, 600, 430, 32);

        buttonFazerPedido.setBackground(new java.awt.Color(51, 51, 51));
        buttonFazerPedido.setFont(new java.awt.Font("Liberation Sans", 1, 24)); // NOI18N
        buttonFazerPedido.setText("Fazer pedido");
        buttonFazerPedido.addActionListener(this::buttonFazerPedidoActionPerformed);
        getContentPane().add(buttonFazerPedido);
        buttonFazerPedido.setBounds(440, 640, 240, 39);

        jLabel8.setFont(new java.awt.Font("Liberation Sans", 0, 18)); // NOI18N
        jLabel8.setText("Quantidade:");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(60, 290, 120, 40);

        cmbCliente.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbCliente.addActionListener(this::cmbClienteActionPerformed);
        getContentPane().add(cmbCliente);
        cmbCliente.setBounds(670, 300, 230, 30);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void buttonAdicionarItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAdicionarItemActionPerformed
        int[] linhasComidas = tabelaComidas.getSelectedRows();
        int[] linhasBebidas = jTable3.getSelectedRows();
        
        if (linhasComidas.length == 0 && linhasBebidas.length == 0) {
            JOptionPane.showMessageDialog(this, "Selecione ao menos um item!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int quantidade = (int) spinQnt.getValue();
        DefaultTableModel carrinhoModel = (DefaultTableModel) jTable5.getModel();

        for (int linha : linhasComidas) {
            double preco = Double.parseDouble(tabelaComidas.getValueAt(linha, 3).toString().replaceAll("[^0-9,.]", "").replace(",", "."));
            carrinhoModel.addRow(new Object[]{tabelaComidas.getValueAt(linha, 0), String.format("R$ %.2f", preco), quantidade, String.format("R$ %.2f", preco * quantidade)});
            valorTotalPedido += (preco * quantidade);
        }

        for (int linha : linhasBebidas) {
            double preco = Double.parseDouble(jTable3.getValueAt(linha, 2).toString().replaceAll("[^0-9,.]", "").replace(",", "."));
            carrinhoModel.addRow(new Object[]{jTable3.getValueAt(linha, 0), String.format("R$ %.2f", preco), quantidade, String.format("R$ %.2f", preco * quantidade)});
            valorTotalPedido += (preco * quantidade);
        }

        lblTotalPedido.setText(String.format("Total Pedido: R$ %.2f", valorTotalPedido));
        tabelaComidas.clearSelection();
        jTable3.clearSelection();
        spinQnt.setValue(1);
    }//GEN-LAST:event_buttonAdicionarItemActionPerformed

    private void buttonFazerPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonFazerPedidoActionPerformed
        if (jTable5.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Carrinho vazio!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Verifica se há um cliente selecionado
        Object selecionado = cmbCliente.getSelectedItem();
        if (!(selecionado instanceof Cliente)) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente válido!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Cliente clienteSelecionado = (Cliente) selecionado;
        
        // 1. Cria a lista que será enviada para o Restaurante
        java.util.ArrayList<ItemPedido> itensDoCarrinho = new java.util.ArrayList<>();
        DefaultTableModel carrinhoModel = (DefaultTableModel) jTable5.getModel();
        
        // 2. Varre o carrinho lendo os dados da tabela
        for (int i = 0; i < carrinhoModel.getRowCount(); i++) {
            String nomeDoItem = (String) carrinhoModel.getValueAt(i, 0);
            int quantidade = (int) carrinhoModel.getValueAt(i, 2);
            
            // Busca o objeto polimórfico (pode vir como ItemComida ou ItemBebida)
            ItemCardapio itemOriginal = buscarItemCardapioPorNome(nomeDoItem);
            
            if (itemOriginal != null) {
                // Instancia o ItemPedido usando o construtor (ItemCardapio item, int qnt)
                ItemPedido novoItemPedido = new ItemPedido(itemOriginal, quantidade);
                
                // Adiciona na lista temporária
                itensDoCarrinho.add(novoItemPedido);
            } else {
                System.err.println("Aviso: Item '" + nomeDoItem + "' não encontrado no cardápio.");
            }
        }
        
        // 3. Chama o método delegado no Restaurante
        restaurante.receberPedido(clienteSelecionado, itensDoCarrinho);

        // 4. Feedback visual e limpeza da tela
        JOptionPane.showMessageDialog(this, "Pedido recebido com sucesso para: " + clienteSelecionado.getNome() + 
                                            "\nTotal do pedido: R$ " + String.format("%.2f", valorTotalPedido));
                                            
        carrinhoModel.setRowCount(0);
        valorTotalPedido = 0.0;
        lblTotalPedido.setText("Total: R$ 0,00");
        
        /*if (jTable5.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Carrinho vazio!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Verifica se há um cliente selecionado
        Object selecionado = jComboBox1.getSelectedItem();
        if (!(selecionado instanceof Cliente)) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente válido!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Cliente clienteSelecionado = (Cliente) selecionado;
        int idPedido = (int) (System.currentTimeMillis() % 100000); // Gera um ID temporário simples
        
        PedidoCliente novoPedido = new PedidoCliente(idPedido); 
        novoPedido.setValorTotal((float) valorTotalPedido);
        
        clienteSelecionado.getConta().addPedido(novoPedido);

        JOptionPane.showMessageDialog(this, "Pedido #" + idPedido + " registrado para: " + clienteSelecionado.getNome() + 
                                            "\nTotal do pedido: R$ " + String.format("%.2f", valorTotalPedido));
                                            
        ((DefaultTableModel) jTable5.getModel()).setRowCount(0);
        valorTotalPedido = 0.0;
        jLabel3.setText("Total Pedido: R$ 0,00");*/
    }//GEN-LAST:event_buttonFazerPedidoActionPerformed

    private void cmbClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbClienteActionPerformed
        // Pode ser utilizado para atualizar informações se o cliente mudar
    }//GEN-LAST:event_cmbClienteActionPerformed
    
    private ItemCardapio buscarItemCardapioPorNome(String nomeItem) {
        // Primeiro procura nas comidas
        for (ItemComida comida : restaurante.getComidas()) {
            if (comida.getNome().equals(nomeItem)) {
                return comida;
            }
        }
        // Se não achou, procura nas bebidas
        for (ItemBebida bebida : restaurante.getBebidas()) {
            if (bebida.getNome().equals(nomeItem)) {
                return bebida;
            }
        }
        return null; // Caso de erro
    }
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ViewCardapio().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonAdicionarItem;
    private javax.swing.JButton buttonFazerPedido;
    private javax.swing.JComboBox<String> cmbCliente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable jTable3;
    private javax.swing.JTable jTable4;
    private javax.swing.JTable jTable5;
    private javax.swing.JLabel lblTotalPedido;
    private javax.swing.JScrollPane scrollCarrinho;
    private javax.swing.JSpinner spinQnt;
    private javax.swing.JScrollPane tabelaBebidas;
    private javax.swing.JTable tabelaComidas;
    // End of variables declaration//GEN-END:variables
}