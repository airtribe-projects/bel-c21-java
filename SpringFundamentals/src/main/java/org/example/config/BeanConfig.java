package org.example.config;

import org.example.Car;
import org.example.Engine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;


@Configuration
@ComponentScan(basePackages = "org.example")
@PropertySource("classpath:application.properties")
public class BeanConfig {

//  @Bean
//  public Car car2() {
//    Car mycar =  new Car("Maruti", "200");
//    mycar.setEngine(engine1());
//    return mycar;
//  }
//
//  @Bean
//  @Scope("prototype")
//  public Car car1() {
//    return new Car("Sedan", "400", engine1());
//  }
//
//  @Bean
//  public Engine engine1() {
//    return new Engine("X100", "200");
//  }
}
