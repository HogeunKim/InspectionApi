package com.autoit.server.InspectionApi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenApiConfig {

	@Value("${api.docs.server-url}")
	private String serverUrl;

	@Value("${api.docs.version}")
	private String apiDocsVersion;

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
				.info(new Info()
						.title("Inspection API")
						.version(apiDocsVersion)
						.description("InspectionApi REST API"))
				.addServersItem(new Server().url(serverUrl));
	}

}
