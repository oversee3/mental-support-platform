package com.mental.support;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.mental.support.dao")
public class MentalSupportApplication {
    public static void main(String[] args) {
        SpringApplication.run(MentalSupportApplication.class, args);
        System.out.println("匿名心理支持平台启动成功！");
    }
}