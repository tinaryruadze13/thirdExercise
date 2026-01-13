package org.example;

import net.datafaker.Faker;

public class StudentTest {
    Faker faker=new Faker();
    private String name;
    private int age;
    private int grade;

    public void setName(String name1){
        name1=faker.name().firstName();
        name=name1;
    }
    public void setAge(int age1){
        age1=faker.number().numberBetween(18,65);
        age=age1;
    }
    public void setGrade(int grade1){
        grade1=faker.number().numberBetween(0,100);
        grade=grade1;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public int getGrade(){
        return grade;
    }
}
