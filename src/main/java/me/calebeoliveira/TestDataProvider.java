package me.calebeoliveira;

import io.micronaut.context.event.StartupEvent;
import io.micronaut.runtime.event.annotation.EventListener;
import jakarta.inject.Singleton;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import me.calebeoliveira.persistence.UserEntity;
import me.calebeoliveira.persistence.UserRepository;

@Singleton
@RequiredArgsConstructor
@Slf4j
public class TestDataProvider {
    private final UserRepository userRepository;

    @EventListener
    public void init(StartupEvent event) {
        final String email = "alice@example.com";
        if(userRepository.findByEmail(email).isEmpty()) {
            final UserEntity alice = new UserEntity();
            alice.setEmail(email);
            alice.setPassword("secret");
            userRepository.save(alice);
            log.debug("Alice user saved into the database");
        }
    }
}
