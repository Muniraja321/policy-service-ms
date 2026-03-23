package net.javaguides.policyservicems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PolicyServiceMsApplication {

    public static void main(String[] args) {
        SpringApplication.run(PolicyServiceMsApplication.class, args);
    }

}
