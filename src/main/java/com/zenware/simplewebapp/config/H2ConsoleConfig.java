package com.zenware.simplewebapp.config;

import org.h2.server.web.JakartaWebServlet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfig {

    @Bean
    @ConditionalOnProperty(prefix = "spring.h2.console", name = "enabled", havingValue = "true")
    public ServletRegistrationBean<JakartaWebServlet> h2ConsoleServletRegistration(
            @Value("${spring.h2.console.path:/h2-console}") String h2ConsolePath) {

        String normalizedPath = h2ConsolePath.endsWith("/") ? h2ConsolePath + "*" : h2ConsolePath + "/*";
        return new ServletRegistrationBean<>(new JakartaWebServlet(), normalizedPath);
    }
}
