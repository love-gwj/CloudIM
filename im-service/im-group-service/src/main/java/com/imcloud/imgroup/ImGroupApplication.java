package com.imcloud.imgroup;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("com.imcloud.imgroup.mapper")
public class ImGroupApplication {
    public static void main(String[] args) {
        SpringApplication.run(ImGroupApplication.class, args);
    }
}
