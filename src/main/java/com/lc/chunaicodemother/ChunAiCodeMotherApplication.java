package com.lc.chunaicodemother;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.lc.chunaicodemother.mapper")
public class ChunAiCodeMotherApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChunAiCodeMotherApplication.class, args);
    }

}
