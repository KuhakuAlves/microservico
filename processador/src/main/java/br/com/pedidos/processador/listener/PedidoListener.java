package br.com.pedidos.processador.listener;

import br.com.pedidos.processador.entity.Pedido;
import br.com.pedidos.processador.entity.enums.Status;
import br.com.pedidos.processador.service.PedidoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PedidoListener {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private final PedidoService pedidoService;

    public PedidoListener(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @RabbitListener(queues = "pedidos.v1.pedido-criado.gerar-processamento")
    public void salvarPedido(Pedido pedido){
        pedido.setStatus(Status.PROCESSADO);
        logger.info("Pedido processado, {} ", pedido);
        pedidoService.salvar(pedido);
        logger.info("Pedido Salvo no banco, {} ", pedido);
    }
}
