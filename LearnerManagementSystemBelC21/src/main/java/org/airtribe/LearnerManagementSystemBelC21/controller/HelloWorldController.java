package org.airtribe.LearnerManagementSystemBelC21.controller;

import org.airtribe.LearnerManagementSystemBelC21.service.LearnerManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloWorldController {
  // GET, POST, PUT, DELETE

  @Autowired
  private LearnerManagementService learnerManagementService;


  @GetMapping("/hello")
  public String helloWorld() {
    return learnerManagementService.executeHelloWorld();
  }
}
