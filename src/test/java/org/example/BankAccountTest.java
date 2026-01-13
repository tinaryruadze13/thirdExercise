package org.example;

import net.datafaker.Faker;

public class BankAccountTest {
    Faker faker=new Faker();
    double balance=faker.number().numberBetween(0.0,700.0);
    public void testCheckLimit(){
        if(balance<100){
            System.out.println("Balance low. Balance:"+balance);
        }else {
            System.out.println("Balance high. Balance:"+balance);
        }
    }

}
