package com.study.animals;

public class Dog extends Animal implements Runnable, Swimmable {

    public Dog(String name, int age){
        super(name, age);
    }

    @Override
    public void makeSound(){
        System.out.println("Gav!");
    }

    public void bark(){
        System.out.println(name + " Gav!");
    }

    public void run(){
        System.out.println(name + " running");
    }

    public void swim(){
        System.out.println(name + " swimming");
    }

}
