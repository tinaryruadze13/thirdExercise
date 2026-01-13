package org.example;

import net.datafaker.Faker;

public class CarTest {
    String brand;
    String model;
    int year;
    Faker faker=new Faker();

    public void testPrintInfo(){
        brand=faker.vehicle().make();
        model=faker.vehicle().model();
        year=faker.number().numberBetween(1900,2025);
        System.out.println("Brand: "+brand+", Model: "+model+", Year: "+year);
    }

}
