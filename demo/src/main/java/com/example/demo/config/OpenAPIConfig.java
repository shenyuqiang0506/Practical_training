package com.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {
    @Bean
    public OpenAPI configuration() {
        return new OpenAPI()
                .info(
                        new Info().title("xxx-demo API 文档").version("v1.0.0")
                )
                ;
    }

    @Bean
    public GroupedOpenApi defaultGroup(){
        return GroupedOpenApi.builder()
                .group("1、Default APIs")
                .pathsToExclude("/admin/**")
                .build();
    }

    @Bean
    public GroupedOpenApi adminGroup(){
        return GroupedOpenApi.builder()
                .group("2、Admin APIs")
                .pathsToMatch("/admin/**")
                .build();
    }

}