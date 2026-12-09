package lk.clean.architecture.cart.api.application.usecase.auth;

import lk.clean.architecture.cart.api._domain.repositories.AccessTokenRepository;
import lk.clean.architecture.cart.api.application.ports.out.RedisRefreshTokenStorePort;
import lk.clean.architecture.cart.api.application.ports.out.TokenHasherPort;

import java.time.Duration;
import java.util.UUID;

record IssuedTokenPair(String accessToken, String rawRefreshToken) {}

class TokenIssuanceHelper {

    private final AccessTokenRepository accessTokenRepository;
    private final TokenHasherPort tokenHasherPort;
    private final RedisRefreshTokenStorePort redisRefreshTokenStorePort;
    private final Duration refreshTokenTtl;

    TokenIssuanceHelper(
            AccessTokenRepository accessTokenRepository,
            TokenHasherPort tokenHasherPort,
            RedisRefreshTokenStorePort redisRefreshTokenStorePort,
            Duration refreshTokenTtl
    ) {
        this.accessTokenRepository = accessTokenRepository;
        this.tokenHasherPort = tokenHasherPort;
        this.redisRefreshTokenStorePort = redisRefreshTokenStorePort;
        this.refreshTokenTtl = refreshTokenTtl;
    }

    IssuedTokenPair issueTokens(UUID userId, String email) {
        String accessToken = accessTokenRepository.generateAccessToken(userId, email);

        String rawRefreshUUID = UUID.randomUUID().toString();
        String hashedRefreshUUID = tokenHasherPort.hash(rawRefreshUUID);
        redisRefreshTokenStorePort.save(hashedRefreshUUID, userId, refreshTokenTtl);

        return new IssuedTokenPair(accessToken, rawRefreshUUID);
    }
}