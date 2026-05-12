package br.tsi.utfpr.fiscal.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FiscalController {

    private static final Logger logger = LoggerFactory.getLogger(FiscalController.class);

    @PostMapping("/fiscal")
    public String executar() {
        logger.info("Servico Fiscal recebeu chamada");
        logger.info("Processando emissao de nota fiscal");
        logger.info("Removendo itens do estoque");
        return "Fiscal executado";
    }
}
