package br.com.microservico.pedidos.api.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor

public class Produto {

    private UUID id = UUID.randomUUID();
    private String nome;
    private Double valor;

    public Produto(){
        this.id = UUID.randomUUID();
    }
}
