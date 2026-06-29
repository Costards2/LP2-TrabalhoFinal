package model; 

import java.util.ArrayList;

/**
 * @author mirella
 */
public class Restaurante {
    private Gerente gerente;
    private Cozinha cozinha;
    private ArrayList<ItemCardapio> cardapio = new ArrayList<ItemCardapio>();
    private ArrayList<Mesa> mesas = new ArrayList<Mesa>();
    private ArrayList<Cliente> clientesAtivos = new ArrayList<Cliente>(); // Adicionado para gerenciar os clientes na memória!

    public Restaurante(Gerente gerente, Cozinha cozinha) {
        this.gerente = gerente;
        this.cozinha = cozinha;
        
        // Dica: Já podemos deixar as mesas criadas automaticamente (ex: 10 mesas fixas)
        for (int i = 1; i <= 10; i++) {
            Mesa mesa = new Mesa();
            mesa.setId(i);
            this.mesas.add(mesa);
        }
    }

    public void cadastrarItemCardapio(ItemCardapio item) {
        if(item == null) {
            return;
        }
        cardapio.add(item);
    }

    public void alterarNomeItemCardapio(String nome, ItemCardapio item) {
        for(ItemCardapio itemCardapio : cardapio) {
            if(itemCardapio.getNome().equals(nome)){
                itemCardapio.setNome(item.getNome());
                itemCardapio.atualizarPreco(item.getPreco());
                
                if(itemCardapio instanceof ItemBebida && item instanceof ItemBebida) {
                    ItemBebida itemBebida = (ItemBebida) itemCardapio;
                    ItemBebida novoItemBebida = (ItemBebida) item;        
                    itemBebida.atualizarFornecedor(novoItemBebida.getFornecedor());
                } else if (itemCardapio instanceof ItemComida && item instanceof ItemComida) {
                    ItemComida comidaCardapio = (ItemComida) itemCardapio;
                    ItemComida comidaNova = (ItemComida) item;
                    comidaCardapio.atualizarDescricao(comidaNova.getDescricao());
                    comidaCardapio.atualizarIngredientes(comidaNova.getIngredientes());
                }
            }
        }
    }

    public void alterarNomeItemCardapio(String nomeAntigo, String nomeNovo) {
        for(ItemCardapio item : cardapio) {
            if(item.getNome().equals(nomeAntigo)){
                item.setNome(nomeNovo);
            }
        }
    }

    public void alterarPrecoItemCardapio(String nome, float precoNovo) {
        for(ItemCardapio item : cardapio) {
            if(item.getNome().equals(nome)){
                item.atualizarPreco(precoNovo);
            }
        }
    }

    public void alterarFornecedorItemCardapio(String nome, String fornecedorNovo) {
        for(ItemCardapio item : cardapio) {
            if(item.getNome().equals(nome) && item instanceof ItemBebida){ // Proteção instanceof
                ((ItemBebida) item).atualizarFornecedor(fornecedorNovo);
            }
        }
    }        

    public void alterarDescricaoItemCardapio(String nome, String descricaoNovo) {
        for(ItemCardapio item : cardapio) {
            if(item.getNome().equals(nome) && item instanceof ItemComida){ // Proteção instanceof
                ((ItemComida) item).atualizarDescricao(descricaoNovo);
            }
        }
    }

    public void alterarIngredientesItemCardapio(String nome, String ingredientesNovo) {
        for(ItemCardapio item : cardapio) {
            if(item.getNome().equals(nome) && item instanceof ItemComida){ // Proteção instanceof
                ((ItemComida) item).atualizarIngredientes(ingredientesNovo);
            }
        }
    }

    public void removerItemCardapio(String nome) {
        for(int i = 0; i < cardapio.size(); i++) {
            if(nome.equals(cardapio.get(i).getNome())) {
                cardapio.remove(i);
                break;
            }
        } 
    }

    public ItemCardapio consultarItemCardapio(String nome) { 
        for(ItemCardapio item : cardapio) {
            if(item.getNome().equals(nome)){
                return item;
            }
        }
        return null;
    }

    // Gerenciamento de Clientes Ativos na Memória
    public void adicionarCliente(Cliente c) {
        this.clientesAtivos.add(c);
    }

    public ArrayList<Cliente> getClientesAtivos() {
        return this.clientesAtivos;
    }

    // Getters e Setters padrão
    public Gerente getGerente() { return gerente; }
    public void setGerente(Gerente gerente) { this.gerente = gerente; }
    public Cozinha getCozinha() { return cozinha; }
    public void setCozinha(Cozinha cozinha) { this.cozinha = cozinha; }
    public ArrayList<ItemCardapio> getCardapio() { return cardapio; }
    public void setCardapio(ArrayList<ItemCardapio> cardapio) { this.cardapio = cardapio; }
    public ArrayList<Mesa> getMesas() { return mesas; }
    public void setMesas(ArrayList<Mesa> mesas) { this.mesas = mesas; }
}