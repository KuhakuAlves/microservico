package br.com.microservico.pedidos.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProdutoDtoInput {
    private String nome;
    private Double valor;
}
