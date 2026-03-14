package com.imcloud.imfriend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("com.imcloud.imfriend.mapper")
public class ImFriendApplication {
    public static void main(String[] args) {
        SpringApplication.run(ImFriendApplication.class, args);
    }
}
