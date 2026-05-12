package br.tsi.utfpr.pagamento.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PagamentoController {

    private final Logger logger = LoggerFactory.getLogger(PagamentoController.class);

    @PostMapping("/pagamento")
    public String executar() {
        logger.info("Servico Pagamento chamado");
        return "Pagamento executado";
    }
}
