package me.calebeoliveira.auth;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.security.annotation.Secured;
import io.micronaut.security.authentication.Authentication;
import io.micronaut.security.rules.SecurityRule;
import lombok.extern.slf4j.Slf4j;

import java.security.Principal;
import java.util.List;

@Secured(SecurityRule.IS_AUTHENTICATED)
@Controller("/secured")
@Slf4j
class SecuredEndpoint {
    @Get("/status")
    public List<Object> status(Principal principal) {
        Authentication details = (Authentication) principal;
        log.debug("User Details: {}", details.getAttributes());
        return List.of(
                details.getName(),
                details.getAttributes().get("hair_color"),
                details.getAttributes().get("language")
        );
    }
}
