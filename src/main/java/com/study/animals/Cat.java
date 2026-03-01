package com.study.animals;

public class Cat extends Animal implements Runnable{

    public Cat(String name, int age){
        super(name, age);
    }

    @Override
    public void makeSound(){
        System.out.println("Meow!");
    }

    public void meow(){
        System.out.println(name + " Meow!");
    }

    public void run(){
        System.out.println(name + " running");
    }
}