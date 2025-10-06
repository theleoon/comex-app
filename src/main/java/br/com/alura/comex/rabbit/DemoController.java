package br.com.alura.comex.rabbit;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.Instant;

@RestController
@RequestMapping("/demo")
public class DemoController {

    private final EventService publisher;

    public DemoController(EventService publisher) {
        this.publisher = publisher;
    }

    @PostMapping("/user-action")
    public String sendUsersAction() {
        var evt = new AuthUserEvent(
                "HASH123456",
                "alura123",
                Boolean.TRUE,
                "AUTH",
                Instant.now()
        );
        publisher.publishUserAction(evt);
        return "Evento enviado, ação de usuário, " + evt;
    }
}

