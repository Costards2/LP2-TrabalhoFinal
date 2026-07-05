package model;

import java.util.ArrayList;

/**
 * Classe responsável por gerenciar o restaurante.
 *
 * @author Costard
 */
public class Restaurante {

    private Gerente gerente;
    private Cozinha cozinha;

    private ArrayList<ItemCardapio> cardapio;
    private ArrayList<ItemComida> comidas;
    private ArrayList<ItemBebida> bebidas;
    private ArrayList<Mesa> mesas;
    private ArrayList<Cliente> clientesAtivos;
    
    private int idPedidos;
    
    private float faturamentoTotal = 0.0f;

    public Restaurante(Gerente gerente, Cozinha cozinha) {
        this.gerente = gerente;
        this.cozinha = cozinha;
        this.idPedidos = 1;

        cardapio = new ArrayList<>();
        comidas = new ArrayList<>();
        bebidas = new ArrayList<>();
        mesas = new ArrayList<>();
        clientesAtivos = new ArrayList<>();

        // Cria automaticamente 10 mesas
        for (int i = 1; i <= 10; i++) {
            Mesa mesa = new Mesa();
            mesa.setId(i);
            mesas.add(mesa);
        }
    }

    /* =========================
       CARDÁPIO
       ========================= */

    public void cadastrarItemCardapio(ItemCardapio item) {
        if (item != null) {
            cardapio.add(item);
        }
    }

    public void cadastrarItemComida(ItemComida item) {
        if (item != null) {
            comidas.add(item);
            cardapio.add(item);
        }
    }

    public void cadastrarItemBebida(ItemBebida item) {
        if (item != null) {
            bebidas.add(item);
            cardapio.add(item);
        }
    }

    public ItemCardapio consultarItemCardapio(String nome) {
        for (ItemCardapio item : cardapio) {
            if (item.getNome().equals(nome)) {
                return item;
            }
        }
        return null;
    }

    public void removerItemCardapio(String nome) {
        for (int i = 0; i < cardapio.size(); i++) {
            if (cardapio.get(i).getNome().equals(nome)) {
                cardapio.remove(i);
                return;
            }
        }
    }

    /* =========================
       ALTERAÇÕES
       ========================= */

    public void alterarNomeItemCardapio(String nomeAntigo, String nomeNovo) {
        ItemCardapio item = consultarItemCardapio(nomeAntigo);

        if (item != null) {
            item.setNome(nomeNovo);
        }
    }

    public void alterarPrecoItemCardapio(String nome, float precoNovo) {
        ItemCardapio item = consultarItemCardapio(nome);

        if (item != null) {
            item.atualizarPreco(precoNovo);
        }
    }

    public void alterarFornecedorItemCardapio(String nome, String fornecedorNovo) {
        ItemCardapio item = consultarItemCardapio(nome);

        if (item instanceof ItemBebida) {
            ((ItemBebida) item).atualizarFornecedor(fornecedorNovo);
        }
    }

    public void alterarDescricaoItemCardapio(String nome, String descricaoNova) {
        ItemCardapio item = consultarItemCardapio(nome);

        if (item instanceof ItemComida) {
            ((ItemComida) item).atualizarDescricao(descricaoNova);
        }
    }

    public void alterarIngredientesItemCardapio(String nome, String ingredientesNovos) {
        ItemCardapio item = consultarItemCardapio(nome);

        if (item instanceof ItemComida) {
            ((ItemComida) item).atualizarIngredientes(ingredientesNovos);
        }
    }

    /**
     * Atualiza todas as informações de um item.
     */
    public void alterarItemCardapio(String nome, ItemCardapio novoItem) {

        ItemCardapio item = consultarItemCardapio(nome);

        if (item == null || novoItem == null) {
            return;
        }

        item.setNome(novoItem.getNome());
        item.atualizarPreco(novoItem.getPreco());

        if (item instanceof ItemBebida && novoItem instanceof ItemBebida) {

            ItemBebida bebidaAtual = (ItemBebida) item;
            ItemBebida bebidaNova = (ItemBebida) novoItem;

            bebidaAtual.atualizarFornecedor(bebidaNova.getFornecedor());

        } else if (item instanceof ItemComida && novoItem instanceof ItemComida) {

            ItemComida comidaAtual = (ItemComida) item;
            ItemComida comidaNova = (ItemComida) novoItem;

            comidaAtual.atualizarDescricao(comidaNova.getDescricao());
            comidaAtual.atualizarIngredientes(comidaNova.getIngredientes());
        }
    }

    /* =========================
       CLIENTES
       ========================= */

    public void adicionarCliente(Cliente cliente) {
        if (cliente != null) {
            clientesAtivos.add(cliente);
        }
    }
    
    public void receberPedido(Cliente cliente, ArrayList<ItemPedido> itens) {
        if (cliente == null || cliente.getConta() == null || itens == null || itens.isEmpty()) {
            System.err.println("Erro: Dados inválidos para gerar o pedido.");
            return;
        }
        
        PedidoCliente novoPedido = new PedidoCliente(this.idPedidos);
        
        for(ItemPedido item : itens) {
            novoPedido.addItemPedido(item);
        }
        
        cliente.getConta().addPedido(novoPedido);
        
        this.idPedidos++;
    }
    
    public void pagarConta(Cliente cliente, boolean bonus) {
        if (cliente == null || cliente.getConta() == null) {
            return;
        }
        
        if(bonus) {
            cliente.getConta().setBonusUsado(cliente.getBonusAcumulado());
        } else {
            cliente.getConta().setBonusUsado(0.0f);
        }
        
        float valorPago = cliente.getConta().fecharConta(cliente);
        this.faturamentoTotal += valorPago;
    }

    /* =========================
       GETTERS E SETTERS
       ========================= */

    public Gerente getGerente() {
        return gerente;
    }

    public void setGerente(Gerente gerente) {
        this.gerente = gerente;
    }

    public Cozinha getCozinha() {
        return cozinha;
    }

    public void setCozinha(Cozinha cozinha) {
        this.cozinha = cozinha;
    }

    public ArrayList<ItemCardapio> getCardapio() {
        return cardapio;
    }

    public void setCardapio(ArrayList<ItemCardapio> cardapio) {
        this.cardapio = cardapio;
    }

    public ArrayList<ItemComida> getComidas() {
        return comidas;
    }

    public void setComidas(ArrayList<ItemComida> comidas) {
        this.comidas = comidas;
    }

    public ArrayList<ItemBebida> getBebidas() {
        return bebidas;
    }

    public void setBebidas(ArrayList<ItemBebida> bebidas) {
        this.bebidas = bebidas;
    }

    public ArrayList<Mesa> getMesas() {
        return mesas;
    }

    public void setMesas(ArrayList<Mesa> mesas) {
        this.mesas = mesas;
    }

    public ArrayList<Cliente> getClientesAtivos() {
        return clientesAtivos;
    }

    public void setClientesAtivos(ArrayList<Cliente> clientesAtivos) {
        this.clientesAtivos = clientesAtivos;
    }
    
    public float getFaturamentoTotal() {
        return this.faturamentoTotal;
    }
}