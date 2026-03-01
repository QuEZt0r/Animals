package com.study.animals;

public class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void makeSound(){
        System.out.println("animal sound");
    }

    public String getInfo(){
        return "Name: " + name + ", Age: " + age;
    }
}

interface Runnable{
    void run();
}

interface Swimmable{
    void swim();
}