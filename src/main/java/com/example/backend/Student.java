package com.example.backend;

public class Student {
    private final String id, name, course;
    public Student(String id,String name,String course){
        this.id = id;
        this.name=name;
        this.course = course;
    }
    public String getId(){
        return id;

    }
    
    public String getcourse(){
        return course;

    }
    public String getname(){
        return name;

    }
    
    

    
}
