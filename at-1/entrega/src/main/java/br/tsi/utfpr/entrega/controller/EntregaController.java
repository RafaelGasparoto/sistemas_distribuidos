package br.tsi.utfpr.entrega.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EntregaController {

    private static final Logger logger = LoggerFactory.getLogger(EntregaController.class);

    @PostMapping("/entrega")
    public String executar() {
        logger.info("Servico Entrega recebeu chamada");
        return "Entrega executado";
    }
}
