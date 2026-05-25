package org.capitec.fraudruleenginespringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class FraudRuleEngineSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(FraudRuleEngineSpringBootApplication.class, args);
    }
}