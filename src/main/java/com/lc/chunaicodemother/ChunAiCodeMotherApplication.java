package com.lc.chunaicodemother;

import dev.langchain4j.community.store.embedding.redis.spring.RedisEmbeddingStoreAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = {RedisEmbeddingStoreAutoConfiguration.class})
@MapperScan("com.lc.chunaicodemother.mapper")
public class ChunAiCodeMotherApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChunAiCodeMotherApplication.class, args);
    }

}
