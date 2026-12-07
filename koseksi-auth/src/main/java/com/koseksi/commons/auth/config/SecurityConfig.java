package com.koseksi.commons.auth.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import com.koseksi.commons.auth.filters.JwtFilter;
import com.koseksi.commons.auth.jwt.JwtUtilityService;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Configuration
@EnableWebSecurity
@ConditionalOnProperty(
	    prefix = "koseksi.auth",
	    name = "enabled",
	    havingValue = "true",
	    matchIfMissing = false
	)
@Slf4j
public class SecurityConfig {
	
	@Bean
	public JwtFilter jwtFilter(
	        UserDetailsService userDetailsService,
	        JwtUtilityService jwtUtilityService) {

	    return new JwtFilter(
	        userDetailsService,
	        jwtUtilityService
	    );
	}
	
	@Bean
	public FilterRegistrationBean<JwtFilter> jwtFilterRegistration(
	        JwtFilter jwtFilter) {

	    FilterRegistrationBean<JwtFilter> registration =
	            new FilterRegistrationBean<>(jwtFilter);

	    registration.setEnabled(false);

	    return registration;
	}

//	@Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//		System.out.println("SecurityConfig.securityFilterChain()");
//		log.info("SecurityConfig.securityFilterChain()");
//		http.csrf(csrf -> csrf.disable())
//				.sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//				.formLogin(form -> form.disable())
//		        .httpBasic(basic -> basic.disable()) 
//				.authorizeHttpRequests(auth -> auth
//						.requestMatchers(new AntPathRequestMatcher("/public/**")).permitAll()
//						.requestMatchers(new AntPathRequestMatcher("/admin/**")).permitAll()
//						.requestMatchers(new AntPathRequestMatcher("/swagger-ui/**")).permitAll()
//					    .requestMatchers(new AntPathRequestMatcher("/v3/api-docs/**")).permitAll()
//						.requestMatchers(new AntPathRequestMatcher("/swagger-ui/**")).permitAll()
//					    .requestMatchers(new AntPathRequestMatcher("/v3/api-docs/swagger-config")).permitAll()
//						.requestMatchers(new AntPathRequestMatcher("/swagger-resources/**")).permitAll()
//					    .requestMatchers(new AntPathRequestMatcher("/webjars/**")).permitAll()
//					    .requestMatchers(new AntPathRequestMatcher("/h2-console/**")).permitAll()
//						.anyRequest().authenticated());
//
//		return http.build();
//	}
	
	
	@Bean
	public SecurityFilterChain securityFilterChain(
	        HttpSecurity http,
	        JwtFilter jwtFilter) throws Exception {

	    log.info("SecurityConfig.securityFilterChain()");

	    http
	        .csrf(csrf -> csrf.disable())

	        .sessionManagement(session ->
	            session.sessionCreationPolicy(
	                SessionCreationPolicy.STATELESS
	            )
	        )

	        .formLogin(form -> form.disable())

	        .httpBasic(basic -> basic.disable())

	        .authorizeHttpRequests(auth -> auth

	            .requestMatchers(
	                new AntPathRequestMatcher("/public/**"),
	                new AntPathRequestMatcher("/user-login/**"),
	                new AntPathRequestMatcher("/swagger-ui/**"),
	                new AntPathRequestMatcher("/v3/api-docs/**"),
	                new AntPathRequestMatcher("/webjars/**"),
	                new AntPathRequestMatcher("/users/register/**"),
                    new AntPathRequestMatcher("/users/login/**")
	            ).permitAll()

	            .anyRequest().authenticated()
	        )

	        .addFilterBefore(
	            jwtFilter,
	            UsernamePasswordAuthenticationFilter.class
	        )

	        .exceptionHandling(exception ->
	            exception.authenticationEntryPoint(
	                (request, response, ex) ->
	                    response.sendError(
	                        HttpServletResponse.SC_UNAUTHORIZED
	                    )
	            )
	        );

	    return http.build();
	}
	
	@Bean
	public AuthenticationManager getAuthenticationManager(AuthenticationConfiguration config) throws Exception {
		log.info("SecurityConfig.getAuthenticationManager()");
		return config.getAuthenticationManager();
	}
	
	@Bean
	public PasswordEncoder getPasswordEncoder() {
		log.info("SecurityConfig.getPasswordEncoder()");
		return new BCryptPasswordEncoder();
	}

}