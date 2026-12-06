package lk.clean.architecture.cart.api.application.ports.out;

import java.util.Optional;
import java.util.UUID;

public interface AccessTokenPort {
    String generateAccessToken(UUID userId, String email);
    Optional<UUID> extractUserIdIfValid(String token);
}