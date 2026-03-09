package br.com.microservico.pedidos.api.mapper;

import br.com.microservico.pedidos.api.dto.PedidoDtoInput;
import br.com.microservico.pedidos.api.entities.Pedido;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

@Mapper(componentModel = "spring")
@Component
public interface PedidoMapper {

    Pedido pedidoDtoToPedido(PedidoDtoInput input);
}
