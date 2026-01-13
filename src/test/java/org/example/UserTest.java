package org.example;

import net.datafaker.Faker;

public class UserTest {
    Faker faker=new Faker();
    String name;
    String email;
    AddressTest address;

    //am konstruqtoridan xdeba address velis shevseba
    public UserTest(String name,String country,String city,String streetName,String streetNumber){
        this.name=name;
        this.address=new AddressTest(faker.address().country(),faker.address().city(),
                faker.address().streetName(),faker.address().streetAddressNumber());
    }

    public UserTest(String name1){
        name=faker.name().firstName();
    }
    public UserTest(String name1,String email1){
        name=faker.name().firstName();
        if(!(email.contains("@"))) {
            email = faker.internet().emailAddress();
        }else{
            email=email1;
        }
    }
}
