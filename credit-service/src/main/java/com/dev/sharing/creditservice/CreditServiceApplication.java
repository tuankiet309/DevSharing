package com.dev.sharing.creditservice;

import com.dev.sharing.common.api.swagger.EnableCommonOpenAPIWithSecurities;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableCommonOpenAPIWithSecurities
@SpringBootApplication
public class CreditServiceApplication {

  public static void main(String[] args) {
    SpringApplication.run(CreditServiceApplication.class, args);
  }
}
