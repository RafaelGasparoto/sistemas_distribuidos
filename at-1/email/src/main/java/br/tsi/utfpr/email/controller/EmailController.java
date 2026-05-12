package br.tsi.utfpr.email.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class EmailController {

    private static final Logger logger = LoggerFactory.getLogger(EmailController.class);

    @PostMapping("/email/comfirmacao-compra")
    public String executarConfirmacaoCompra() {
        logger.info("Servico Email recebeu chamada para confirmacao de compra");
        return "Email de confirmacao de compra executado";
    }

    @PostMapping("/email/pagamento")
    public String executarPagamento() {
        logger.info("Servico Email recebeu chamada para pagamento");
        return "Email de pagamento executado";
    }

    @PostMapping("/email/fiscal")
    public String executarFiscal() {
        logger.info("Servico Email recebeu chamada para nota fiscal");
        return "Email de nota fiscal executado";
    }

    @PostMapping("/email/entrega")
    public String executarEntrega() {
        logger.info("Servico Email recebeu chamada para entrega");
        return "Email de entrega executado";
    }
}
