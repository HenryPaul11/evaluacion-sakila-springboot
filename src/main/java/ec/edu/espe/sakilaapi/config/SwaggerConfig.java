package ec.edu.espe.sakilaapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sakila API REST")
                        .version("1.0.0")
                        .description(
                                "API REST desarrollada con Spring Boot conectada a la base de datos Sakila en MySQL. " +
                                "Permite gestionar actores y consultar películas. " +
                                "Proyecto: Examen Práctico U2 - Henry Sosapanta"
                        )
                );
    }
}
