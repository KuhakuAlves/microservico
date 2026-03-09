package br.com.pedidos.processador.service;

import br.com.pedidos.processador.entity.ItemPedido;
import br.com.pedidos.processador.entity.Pedido;
import br.com.pedidos.processador.repository.PedidoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final PedidoRepository pedidoRepository;
    private final ProdutoService produtoService;
    private final ItemPedidoService itemPedidoService;

    public PedidoService(PedidoRepository pedidoRepository, ProdutoService produtoService, ItemPedidoService itemPedidoService) {
        this.pedidoRepository = pedidoRepository;
        this.produtoService = produtoService;
        this.itemPedidoService = itemPedidoService;
    }

    public void salvar(Pedido pedido){
        produtoService.salvar(pedido.getItems());

        List<ItemPedido> itemPedidos = itemPedidoService.salvar(pedido.getItems());

        pedido = pedidoRepository.save(pedido);

        itemPedidoService.updatePedido(itemPedidos, pedido);

        logger.info("Pedido salvo, {}", pedido);
    }
}
