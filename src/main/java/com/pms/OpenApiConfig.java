package com.pms;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//import com.sun.tools.classfile.InnerClasses_attribute.Info;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfig {
	
	 @Bean
	    public OpenAPI customOpenAPI() {
	        return new OpenAPI()
	                .info(new Info()
	                        .title("Product REST API Documentation")
	                        .description("This REST API provides endpoints to perform CRUD operations on products.")
	                        .version("1.1")
	                       
	                        .license(new License()
	                                .name("Sathya License")
	                                .url("http://www.sathyatech.com/license"))
	                );
	    }
	

}
