package org.example;

import net.datafaker.Faker;

import java.util.Objects;
//bolo davalebistvis klasi
public class StudentsTest {
    Faker faker=new Faker();
    String name;
    String studentID;

    public StudentsTest(String name,String studentID){
        this.name=name;
        this.studentID=faker.idNumber().valid();
    }

    //metodis gadafarva rom moxdes da ara overloading,gadmovcemt Object tipis parametrs
    public boolean equals(Object student){
        //vamowmebt tu ertidaigive obieqtia daabrunos true
        if(this == student){
            return true;
        }
        //object tipis obieqti gadamyavs StudentsTest tipis obieqtad
        StudentsTest s=(StudentsTest) student;
        //vadareb ID-is da daabrunebs true-s an false-s
        return studentID.equals(((StudentsTest) student).studentID);
    }
}
