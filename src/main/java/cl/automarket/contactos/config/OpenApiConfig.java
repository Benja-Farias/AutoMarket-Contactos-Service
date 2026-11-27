package cl.automarket.contactos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    OpenAPI contactOpenApi() {
        return new OpenAPI()
                .info(new Info().title("AutoMarket - Consultas").version("1.0"))
                .addServersItem(new Server().url("/"));
    }
}
