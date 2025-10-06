package br.com.alura.comex.rabbit;

import java.time.Instant;

public record AuthUserEvent(String token, String userName, Boolean active, String type, Instant occurredAt) {
}
