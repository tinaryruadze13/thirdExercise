package org.example;

import net.datafaker.Faker;

public class CalculatorTest {
    Faker faker=new Faker();
    public double testMultiply(double a,double b){
        a=faker.number().numberBetween(1.0,50.0);
        b=faker.number().numberBetween(1.0,100.0);
        return a*b;
    }
    public double testMultiply(double a,double b,double c){
        a=faker.number().numberBetween(-10.0,60.0);
        b=faker.number().numberBetween(-20.0,100.0);
        c=faker.number().numberBetween(0.0,200.0);
        return a*b*c;
    }
}
