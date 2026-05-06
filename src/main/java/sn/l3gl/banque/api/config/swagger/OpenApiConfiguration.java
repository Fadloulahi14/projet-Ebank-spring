package sn.l3gl.banque.api.config.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI defineOpenApi() {

        Server localServer = new Server();
        localServer.setUrl("http://localhost:8081");

        Server prodServer = new Server();
        prodServer.setUrl("https://api.banque.example.com");

        Contact contact = new Contact();
        contact.setName("Ecole 221");
        contact.setEmail("ecole221@gmail.com");
        contact.setUrl("https://ecole221.sn");

        License license = new License();
        license.setName("MIT License");
        license.setUrl("https://opensource.org/licenses/MIT");

        Info info = new Info()
                .title("Banking API")
                .version("1.0.0")
                .contact(contact)
                .license(license);

        SecurityScheme bearerScheme = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .name("Bearer Auth");

        Tag authTag = new Tag().name("Authentification");
        Tag clientsTag = new Tag().name("Clients");
        Tag comptesTag = new Tag().name("Comptes");

        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer, prodServer))
                .tags(List.of(authTag, clientsTag, comptesTag))
                .addSecurityItem(new SecurityRequirement().addList("Bearer Auth"))
                .components(new Components().addSecuritySchemes("Bearer Auth", bearerScheme));
    }
}
