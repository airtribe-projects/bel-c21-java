package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class Car {

  @Value("${car.carType}")
  private String carType;

  @Value("${car.carModel}")
  private String carModel;

  @Autowired
  private Engine engine;

  public Car(@Value("${car.carType}") String carType, @Value("${car.carModel}") String carModel, Engine engine) {
    this.carType = carType;
    this.engine = engine;
    this.carModel = carModel;
  }

  public Engine getEngine() {
    return engine;
  }

  public void setEngine(Engine engine) {
    this.engine = engine;
  }

  public String getCarType() {
    return carType;
  }

  public void setCarType(String carType) {
    this.carType = carType;
  }

  public String getCarModel() {
    return carModel;
  }

  public void setCarModel(String carModel) {
    this.carModel = carModel;
  }

  public void startCar() {
    engine.startEngine();
    System.out.println("Car model " + carModel + " car type " + carType);
  }
}
