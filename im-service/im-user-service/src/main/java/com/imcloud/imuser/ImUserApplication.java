package com.imcloud.imuser;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("com.imcloud.imuser.mapper")
public class ImUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(ImUserApplication.class, args);
    }
}
