package com.koseksi.commons.auth.config.auto;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@AutoConfiguration
//@ComponentScan(basePackages = "com.koseksi.commons.auth")
//@EnableJpaRepositories(
//    basePackages = "com.koseksi.commons.auth.repository"
//)
//@ConditionalOnProperty(
//	    prefix = "koseksi.auth",
//	    name = "enabled",
//	    havingValue = "true",
//	    matchIfMissing = false
//	)

@Import({
    AuthEnabledConfiguration.class,
    AuthDisabledConfiguration.class
})
@Slf4j
public class AuthAutoConfiguration {

    @PostConstruct
    public void init() {
        log.info("AUTH AUTO CONFIG LOADED");
    }
}