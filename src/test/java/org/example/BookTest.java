package org.example;

import net.datafaker.Faker;

public class BookTest {
    Faker faker=new Faker();
    String title=faker.book().title();
    String author=faker.book().author();
    int pages=faker.number().numberBetween(0,1000);

    public String toString(){
        System.out.println("Title:"+title+" Author:"+author+" Pages:"+pages);
        return null;
    }
}
