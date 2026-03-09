package br.com.pedidos.processador.service;

import br.com.pedidos.processador.entity.ItemPedido;
import br.com.pedidos.processador.entity.Pedido;
import br.com.pedidos.processador.repository.ItemPedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;

    public ItemPedidoService(ItemPedidoRepository itemPedidoRepository) {
        this.itemPedidoRepository = itemPedidoRepository;
    }

    public List<ItemPedido> salvar(List<ItemPedido> itens) {
        return itemPedidoRepository.saveAll(itens);
    }

    public void salvar(ItemPedido itemPedido){
        itemPedidoRepository.save(itemPedido);
    }

    public void updatePedido(List<ItemPedido> itemPedidos, Pedido pedido) {
        itemPedidos.forEach(itemPedido -> {
            itemPedido.setPedido(pedido);
            salvar(itemPedido);
        });
    }
}
