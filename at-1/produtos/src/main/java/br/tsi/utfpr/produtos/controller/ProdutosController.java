package br.tsi.utfpr.produtos.controller;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.tsi.utfpr.produtos.model.Produto;

@RestController
public class ProdutosController {
    private final Logger logger = LoggerFactory.getLogger(ProdutosController.class);

    private final List<Produto> produtos = Arrays.asList(
            new Produto("Notebook Gamer", 4999.90),
            new Produto("Desktop Ultra", 3899.50));

    @GetMapping("/produtos")
    public List<Produto> listarTodos() {
        logger.info("Servico Produtos chamado");
        return produtos;
    }
}
