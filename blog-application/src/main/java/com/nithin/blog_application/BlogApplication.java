package com.nithin.blog_application;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@OpenAPIDefinition(
		info = @Info(
				title = "Blog Application API",
				version = "1.0",
				description = "This API allows CRUD operations on users and blog posts"
		),
		servers = {
				@Server(url = "http://localhost:8089", description = "Local Server on laptop")
		}
)
@SpringBootApplication
public class BlogApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
	}
    @Bean
	public  ModelMapper modelMapper(){
		return new ModelMapper();
	}

}
// to run the application, use the command: mvn spring-boot:run
// run from folder where pom.xml is located
// or use the command: java -jar target/blog-application-0.0.1
