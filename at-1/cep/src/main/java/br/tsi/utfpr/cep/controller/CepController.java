package br.tsi.utfpr.cep.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import br.tsi.utfpr.cep.model.Endereco;

@RestController
public class CepController {

    private final Logger logger = LoggerFactory.getLogger(CepController.class);

    @GetMapping("/cep/{cep}")
    public Endereco executar(@PathVariable() String cep) {
        logger.info("Servico Cep chamado, CEP: {}", cep);
        return new Endereco(
                cep,
                "Avenida Ministro Cirne Lima, 1000",
                "Coopagro",
                "Toledo",
                "PR");
    }

}
