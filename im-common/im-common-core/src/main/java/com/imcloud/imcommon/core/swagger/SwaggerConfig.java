package com.imcloud.imcommon.core.swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.oas.annotations.EnableOpenApi;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration
@EnableOpenApi
public class SwaggerConfig {

    @Bean
    public Docket createRestApi(String groupName, String basePackage) {
        return new Docket(DocumentationType.OAS_30)
            .groupName(groupName)
            .apiInfo(apiInfo())
            .select()
            .apis(RequestHandlerSelectors.basePackage(basePackage))
            .paths(PathSelectors.any())
            .build();
    }

    @Bean
    public Docket userApi() {
        return createRestApi("用户服务", "com.imcloud.imuser");
    }

    @Bean
    public Docket messageApi() {
        return createRestApi("消息服务", "com.imcloud.immessage");
    }

    @Bean
    public Docket friendApi() {
        return createRestApi("好友服务", "com.imcloud.imfriend");
    }

    @Bean
    public Docket groupApi() {
        return createRestApi("群组服务", "com.imcloud.imgroup");
    }

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
            .title("IM-Cloud API Documentation")
            .description("即时通讯云平台 RESTful API")
            .contact(new Contact("IM-Cloud", "https://im-cloud.com", "support@im-cloud.com"))
            .version("1.0.0")
            .build();
    }
}
