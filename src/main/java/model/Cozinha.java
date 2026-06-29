package model; 

import java.util.ArrayList;

/**
 * @author mirella
 */
public class Cozinha {
    private ArrayList<PedidoCliente> listaPedidos = new ArrayList<PedidoCliente>();

    public Cozinha() {
    }

    // Tipado com <PedidoCliente> para evitar avisos do compilador
    public ArrayList<PedidoCliente> getListaPedidos() {
        return listaPedidos;
    }

    public void setListaPedidos(ArrayList<PedidoCliente> listaPedidos) {
        this.listaPedidos = listaPedidos;
    }
    
    public void addPedido(PedidoCliente pedido){
        listaPedidos.add(pedido);
    }

    public ArrayList<PedidoCliente> verPedidosAbertos(){
        return listaPedidos;
    }
     
    public void entregarPedido(PedidoCliente pedido){
        pedido.setStatusPedido("Entregue"); // Ajustado para "Entregue" com E maiúsculo, se preferir padronizar
        listaPedidos.remove(pedido);
    }
}