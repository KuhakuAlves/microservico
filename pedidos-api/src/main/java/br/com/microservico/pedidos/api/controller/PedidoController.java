package br.com.microservico.pedidos.api.controller;

import br.com.microservico.pedidos.api.dto.PedidoDtoInput;
import br.com.microservico.pedidos.api.entities.Pedido;
import br.com.microservico.pedidos.api.mapper.PedidoMapper;
import br.com.microservico.pedidos.api.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Pedidos", description = "Api para gerenciar pedidos")
@RestController
@RequestMapping("/api/v1/pedidos")
public class PedidoController {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private PedidoMapper pedidoMapper;

    @Autowired
    private PedidoService pedidoService;

    @Operation(summary = "Cria um novo pedido", description = "Contem as operações para criar um novo pedido",
    responses = @ApiResponse(responseCode = "201", description = "Recurso criado com sucesso",
    content = @Content(mediaType = "application/json", schema = @Schema(implementation = Pedido.class)))
    )
    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody PedidoDtoInput pedidoDtoInput){
        logger.info("Pedido recebido {}", pedidoDtoInput.toString());
        Pedido pedido = pedidoMapper.pedidoDtoToPedido(pedidoDtoInput);
        pedido = pedidoService.enfileirarPedido(pedido);
        logger.info("Pedido devolvido {}", pedido.toString());
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }
}
