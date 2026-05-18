package com.ai.trainingbot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.config.*;

@Configuration
public class WebFluxConfig
        implements WebFluxConfigurer {

    @Override
    public void addCorsMappings(
            CorsRegistry registry
    ) {

        registry.addMapping("/**")
                .allowedOrigins("*")
                .allowedMethods("*");
    }
}