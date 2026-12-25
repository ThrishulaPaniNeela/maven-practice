package com.example.backend;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
public class Main {
    public static void main(String[] args) throws JsonProcessingException{
        Student s = new Student("101","pani","CSE");
        ObjectMapper obj = new ObjectMapper();
        String json = obj.writerWithDefaultPrettyPrinter().writeValueAsString(s);

        System.out.println(" Student JSOn : "+ json);

    }
    
}
