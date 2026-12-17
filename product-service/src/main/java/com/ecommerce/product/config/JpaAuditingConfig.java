package com.ecommerce.product.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.nio.file.attribute.UserPrincipal;
import java.util.Optional;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class JpaAuditingConfig {

//    @Bean
//    public AuditorAware<Long> auditorAware() {
//        return () -> {
//            Authentication authentication =
//                    SecurityContextHolder.getContext().getAuthentication();
//
//            if (authentication == null ||
//                    !authentication.isAuthenticated() ||
//                    !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
//                return Optional.empty();
//            }
//
//            return Optional.of(principal.getName());
//        };
//    }
}
