package br.com.microservico.pedidos.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemPedidoDtoInput {
    private Integer quantidade;
    private ProdutoDtoInput produto;
    private Double valorTotal;
    private String emailNotificacao;
}
