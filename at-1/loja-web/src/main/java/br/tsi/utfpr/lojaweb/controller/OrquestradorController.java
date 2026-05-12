package br.tsi.utfpr.lojaweb.controller;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import br.tsi.utfpr.lojaweb.model.Endereco;
import br.tsi.utfpr.lojaweb.model.Produto;

@RestController
@RequestMapping("/api")
public class OrquestradorController {

    private final Logger logger = LoggerFactory.getLogger(OrquestradorController.class);
    private final RestTemplate restTemplate;

    public OrquestradorController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/produtos")
    public ResponseEntity<List<Produto>> chamarProdutos() {
        logger.info("Chamando servico Produtos");

        Produto[] response = restTemplate.getForObject("http://localhost:8081/produtos", Produto[].class);

        List<Produto> produtos = response != null ? Arrays.asList(response) : List.of();

        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/cep")
    public ResponseEntity<Endereco> chamarCep(@RequestParam(name = "cep") String cep) {
        logger.info("Chamando servico Cep para CEP {}", cep);

        Endereco response = restTemplate.getForObject("http://localhost:8082/cep/{cep}", Endereco.class, cep);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/finalizar-compra")
    public ResponseEntity<String> finalizarCompra(@RequestBody List<Produto> produtos) {
        logger.info("Iniciando finalizacao de compra para {} itens ", produtos.size());

        restTemplate.postForEntity("http://localhost:8083/email/comfirmacao-compra", null, String.class);
        logger.info("E-mail de confirmacao de compra enviado");

        restTemplate.postForEntity("http://localhost:8084/pagamento", null, String.class);
        logger.info("Transacao de pagamento realizada");

        restTemplate.postForEntity("http://localhost:8083/email/pagamento", null, String.class);
        logger.info("E-mail com resultado do pagamento enviado");

        restTemplate.postForEntity("http://localhost:8086/fiscal", null, String.class);
        logger.info("Nota fiscal gerada e estoque baixado");

        restTemplate.postForEntity("http://localhost:8083/email/fiscal", null, String.class);
        logger.info("E-mail com nota fiscal enviado");

        restTemplate.postForEntity("http://localhost:8085/entrega", null, String.class);
        logger.info("Produtos disponibilizados para entrega");

        restTemplate.postForEntity("http://localhost:8083/email/entrega", null, String.class);
        logger.info("E-mail com dados da entrega enviado");

        return ResponseEntity.ok("Compra confirmada");
    }
}
