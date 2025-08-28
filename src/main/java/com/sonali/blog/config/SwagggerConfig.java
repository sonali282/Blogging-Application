package com.sonali.blog.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
	    info = @Info(
	        title = "Blogging Application : Backend Course",
	        version = "1.0",
	        		description = "APIs for managing the blog application.\n This project is developed by Sonali Priya.\n It covers CRUD operations and authentication.",
	        contact = @Contact(
	            name = "Sonali",
	            email = "priyamanit99@gmail.com"
	        ),
	        license = @License(
	            name = "Apache 2.0",
	            url = "https://www.apache.org/licenses/LICENSE-2.0.html"
	        )	        		
	    ),servers = {
                @Server(url = "http://localhost:8080", description = "Local Server")
        }
	)
public class SwagggerConfig {

}
