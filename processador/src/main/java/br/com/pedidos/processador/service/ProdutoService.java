package br.com.pedidos.processador.service;

import br.com.pedidos.processador.entity.ItemPedido;
import br.com.pedidos.processador.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public void salvar(List<ItemPedido> itens) {
        itens.forEach(item -> produtoRepository.save(item.getProduto()));
    }
}
