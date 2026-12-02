package com.koseksi.commons.auth.config.auto;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.koseksi.commons.auth.config.SecurityConfig;

@Configuration
@ConditionalOnProperty(
    prefix = "koseksi.auth",
    name = "enabled",
    havingValue = "true"
)
@ComponentScan(basePackages = {
    "com.koseksi.commons.auth.jwt",
    "com.koseksi.commons.auth.service"
})
@EntityScan(basePackages = "com.koseksi.commons.auth.domain")
@EnableJpaRepositories(
    basePackages = "com.koseksi.commons.auth.repository"
)
@Import(SecurityConfig.class)
public class AuthEnabledConfiguration {
}
