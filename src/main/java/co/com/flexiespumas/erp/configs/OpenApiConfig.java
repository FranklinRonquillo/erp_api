package co.com.flexiespumas.erp.configs;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        Server rrhhServer = new Server();
        rrhhServer.url("https://hqedejv4h2.execute-api.us-east-1.amazonaws.com/dev/api2/");
        rrhhServer.setDescription("Server Url in DEV environment");

        Server rrhhQaServer = new Server();
        rrhhQaServer.url("https://hqedejv4h2.execute-api.us-east-1.amazonaws.com/qa/api2/");
        rrhhQaServer.setDescription("Server Url in QA environment");

        Server rrhhUatServer = new Server();
        rrhhUatServer.url("https://hqedejv4h2.execute-api.us-east-1.amazonaws.com/uat/api2/");
        rrhhUatServer.setDescription("Server Url in UAT environment");

        Server localServer = new Server();
        localServer.url("http://localhost:8080/api-erp");
        localServer.setDescription("Server Url in local environment");

        Server prodServer = new Server();
        prodServer.url("--------");
        prodServer.setDescription("Server Url in Production environment");

        Contact contact = new Contact();
        contact.setEmail("administracion@nelumbo.com.co");
        contact.setName("Nelumbo Consultores");
        contact.setUrl("https://nelumboconsultores.com");

        Info info = new Info();
        info.setTitle("API Master");
        info.version("1.0");
        info.contact(contact);
        info.description(DESCRIPTION_ERRORS_PROJECT);
        return new OpenAPI().info(info).servers(List.of(localServer, rrhhServer, rrhhQaServer, rrhhUatServer))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }

    public static final String DESCRIPTION_ERRORS_PROJECT =
            """
                    <div style="border: 1px solid #ccc; padding: 10px; background-color: #f9f9f9;">
                    <h2 style="text-align: center;">Error Codes ↓</h2>
                    <details>
                    <summary style="font-size: larger; font-weight: bold;">Error Code Details</summary>
                                       
                    <h2 style="text-align: center;">Queries and Data Request</h2>
                       
                    <ul>
                      <li><strong>C01</strong> - Request exception</li>
                      <li><strong>C02</strong> - Query Exception</li>
                      <li><strong>C03</strong> - Validation Exception</li>
                      <li><strong>N01</strong> - NotFound Exception:</li>
                    </ul>
                       
                    <h3 style="text-align: center;">NotFound Exception</h3>
                       
                    <ul>
                      <li><strong>N01GNR01</strong> - Id was not found</li>
                      <li><strong>N01GNR02</strong> - Name was not found</li>
                      <li><strong>N01GNR03</strong> - Code was not found (batchCode o sku code)</li>
                      <li><strong>N01GNR04</strong> - Email was not found</li>
                       <li><strong>N01GNRC01</strong> - The object was not found</li>
                       <li><strong>N01GNRC02</strong> - An error occurred while communicating with the checker service</li>
                    </ul>
                    <h3 style="text-align: center;">BadRequestException</h3>
                    <ul>
                                        
                    <ul>
                    <h3 style="text-align: center;">Users</h3>
                    <li><strong>C01USER01</strong> - The user was not found</li>
                    <li><strong>C01USER02</strong> - The user is inactive</li>
                    <li><strong>C01USER03</strong> - The user is locked</li>
                    <li><strong>C01USER04</strong> - The user is suspended</li>
                    <li><strong>C01USER05</strong> - The password has been updated</li>
                    <li><strong>C01USER06</strong> - Verify that the password matches</li>
                    <li><strong>C01USER07</strong> - The user already exist</li>
                    <li><strong>C01USER08</strong> - The profile status is already in use, cannot be deleted</li>
                    <li><strong>C01USER09</strong> - No more access codes can be requested, please contact an administrator</li>
                    <li><strong>C01USER10</strong> - There are no active requests for password change</li>
                    <li><strong>C01USER11</strong> - Invalid access code, please verify</li>
                    <li><strong>C01USER12</strong> - The user has been blocked because he exceeded the maximum number of attempts</li>
                    <li><strong>C01USER13</strong> - The access code is expired, please request a new one</li>
                    </ul>
                                        
                    <ul>
                    <h3 style="text-align: center;">Role</h3>
                    <li><strong>C01ROLE01</strong> - The role cannot be deleted because is a superadmin role</li>
                    <li><strong>C01ROLE02</strong> - The role cannot be deleted, it has assigned users</li>
                    </ul>
                                        
                    <ul>
                    <h3 style="text-align: center;">Module</h3>
                    <li><strong>C01MODU01</strong> - The module is not a parent module</li>
                    </ul>
                                        
                    <ul>
                    <h3 style="text-align: center;">Permission</h3>
                    <li><strong>C01PERM01</strong> - Permission type invalid</li>
                    <li><strong>C01PERM02</strong> - The permissions list cannot be empty</li>
                    </ul>
                                        
                    <ul>
                    <h3 style="text-align: center;">SenderService</h3>
                    <li><strong>C01SNDR01</strong> - Message could not be sent to the mobile phone</li>
                    <li><strong>C01SNDR02</strong> - Unable to obtain contact information, please contact the administrator</li>
                    <li><strong>C01SNDR03</strong> - Message could not be sent to email</li>
                    </ul>
                                        
                    <ul>
                    <h3 style="text-align: center;">Setting Parameter</h3>
                    <li><strong>C01STTP01</strong> - Json conversion error</li>
                    </ul>
                                        
                    <ul>
                    <h3 style="text-align: center;">Setting</h3>
                    <li><strong>C01STNG01</strong> - The column was not found</li>
                    </ul>
                                        
                    </ul>
                                           
                    <h3 style="text-align: center;">JWT Exceptions</h3>
                       
                    <ul>
                      <li><strong>J01</strong> - Request exception</li>
                      <li><strong>J02</strong> - Invalid token</li>
                    </ul>
                    <h3 style="text-align: center;">Internal Server Error</h3>
                       
                    <ul>
                      <li><strong>I01</strong> - Internal Server Exception</li>
                    </ul>
                    <h3 style="text-align: center;">Security Exceptions</h3>
                       
                    <ul>
                      <li><strong>S01</strong> - Security Exception</li>
                    </ul>
                                       
                    </details>
                    </div>
                    """;


}
