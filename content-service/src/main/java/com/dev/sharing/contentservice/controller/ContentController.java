package com.dev.sharing.contentservice.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/contents")
@Slf4j
public class ContentController {
  @GetMapping
  public ResponseEntity<String> getContents(){
    log.debug("some one call me");
    return ResponseEntity.ok("Hello");
  }

}
