package org.example;

import net.datafaker.Faker;

public class AddressTest {
    Faker faker=new Faker();
    //Tu uparametro constructorit sheiqmneba obieqti,mashin miigebs am mnishvnelobebs
    String country = faker.address().country();
    String city = faker.address().cityName();
    String streetName = faker.address().streetName();
    String streetNumber = faker.address().streetAddressNumber();

    //User klasidan sheqmnis shemtxvevashi miigebs iqidan gadmocemul faker-is mnishvnelobebs
    public AddressTest(String country,String city,String streetName,String streetNumber) {
        this.country = country;
        this.city = city;
        this.streetName = streetName;
        this.streetNumber = streetNumber;
    }
}
