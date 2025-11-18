package me.calebeoliveira.auth;

import io.micronaut.core.annotation.NonNull;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.HttpRequest;
import io.micronaut.security.authentication.AuthenticationRequest;
import io.micronaut.security.authentication.AuthenticationResponse;
import io.micronaut.security.authentication.provider.AuthenticationProvider;
import io.micronaut.security.authentication.provider.HttpRequestAuthenticationProvider;
import jakarta.inject.Singleton;
import lombok.RequiredArgsConstructor;
import me.calebeoliveira.persistence.UserEntity;
import me.calebeoliveira.persistence.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

@Singleton
@RequiredArgsConstructor
public class JDBCAuthenticationAuthProvider<B> implements HttpRequestAuthenticationProvider<B> {

    private static final Logger LOG = LoggerFactory.getLogger(JDBCAuthenticationAuthProvider.class);
    private final UserRepository userRepository;

    @Override
    public @NonNull AuthenticationResponse authenticate(@Nullable HttpRequest<B> requestContext,
                                                        @NonNull AuthenticationRequest<String, String> authRequest) {
        final String identity = authRequest.getIdentity();
        LOG.debug("User {} tries to login.", identity);

        final Optional<UserEntity> maybeUser = userRepository.findByEmail(identity);
        if(maybeUser.isPresent()) {
            LOG.debug("Found user: {}", maybeUser.get().getEmail());
            final String secret = authRequest.getSecret();
            if(maybeUser.get().getPassword().equals(secret)) {
                LOG.debug("User logged in.");
                final HashMap<String, Object> attributes = new HashMap<>();
                attributes.put("hair_color", "brown");
                attributes.put("language", "en");
                return AuthenticationResponse.success(identity,
                        List.of("ROLE_USER"),
                        attributes);
            } else {
                LOG.debug("Wrong password provider for user {}", identity);
            }
        } else {
            LOG.debug("No user found with email: {}", identity);
        }

        throw AuthenticationResponse.exception("Wrong username or password");
    }
}
