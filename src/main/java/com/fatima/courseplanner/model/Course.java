package com.fatima.courseplanner.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {

    @Id
    private String code;
    private String name;
    private int credits;

    public Course(String code, String name, int credits){
        this.code = code;
        this.name = name;
        this.credits = credits;
    }
    public Course(){

    }
    public String getCode(){
        return code;
    }
    public String getName(){
        return name;
    }
    public int getCredits(){
        return credits;
    }
    public void setCode(String code){
        this.code = code;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setCredits(int credits){
        this.credits = credits;
    }
}
