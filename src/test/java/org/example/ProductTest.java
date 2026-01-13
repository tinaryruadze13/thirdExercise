package org.example;

import net.datafaker.Faker;

public class ProductTest {
    Faker faker=new Faker();
    double price=faker.number().randomDouble(2,1,500);
    int discount=faker.number().numberBetween(1,50);
    public double testDiscountedPrice(){
        //discount-s aklebs rogorc procents
        double newprice=price-price*discount/100;
        return newprice;
    }
}
