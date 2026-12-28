package com.dev.sharing.identityservice;

import com.dev.sharing.common.api.exception.EnableDevSharingExceptionHandler;
import com.dev.sharing.common.api.swagger.EnableCommonOpenAPIWithSecurities;
import com.dev.sharing.identityservice.repository.UserRepository;
import java.time.ZoneOffset;
import java.util.TimeZone;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableCommonOpenAPIWithSecurities
@EnableDevSharingExceptionHandler
@RequiredArgsConstructor
@EnableFeignClients
public class IdentityServiceApplication implements CommandLineRunner {

    private final UserRepository userRepository;
    public static void main(String[] args) {
        // Run in UTC wherever the service is deployed; the Postgres driver also sends this zone to
        // the server, and OS-specific names like "Asia/Saigon" are rejected by newer Postgres images
        TimeZone.setDefault(TimeZone.getTimeZone(ZoneOffset.UTC));
        SpringApplication.run(IdentityServiceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        userRepository.findById(1L).ifPresent(user -> {
            int a =1;
        });
        int b=2;
    }

}
