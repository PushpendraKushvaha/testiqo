package com.testiqo.exam.engine.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CORSConfiguration implements WebMvcConfigurer {

  @Autowired private MessageSource messageSource;

  @Value("${cors.mapping.endpoints}")
  private String mappingEndpoint;

  @Value("${cors.allowed.origin}")
  private String allowedOrigin;

  @Override
  public void addCorsMappings(CorsRegistry registry) {
    registry
        .addMapping(mappingEndpoint)
        .allowedOrigins(allowedOrigin)
        .allowedMethods("*")
        .allowedHeaders("*")
        .allowCredentials(false)
        .maxAge(3600);
  }
}
