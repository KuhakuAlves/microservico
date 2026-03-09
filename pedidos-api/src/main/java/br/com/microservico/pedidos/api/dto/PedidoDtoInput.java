package br.com.microservico.pedidos.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDtoInput {
    private String cliente;
    private List<ItemPedidoDtoInput> items;
    private Double valorTotal;
    private String emailNotificacao;
}
