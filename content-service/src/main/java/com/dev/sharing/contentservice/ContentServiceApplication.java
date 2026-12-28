package com.dev.sharing.contentservice;

import com.dev.sharing.common.api.swagger.EnableCommonOpenAPIWithSecurities;
import java.time.ZoneOffset;
import java.util.TimeZone;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableCommonOpenAPIWithSecurities
public class ContentServiceApplication {

  public static void main(String[] args) {
    // Run in UTC wherever the service is deployed; the Postgres driver also sends this zone to
    // the server, and OS-specific names like "Asia/Saigon" are rejected by newer Postgres images
    TimeZone.setDefault(TimeZone.getTimeZone(ZoneOffset.UTC));
    SpringApplication.run(ContentServiceApplication.class, args);
  }

}
