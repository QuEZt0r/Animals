package com.study.animals;

public class Program {

    public static void main(String[] args){

        Animal[] animals = new Animal[2];
        animals[0] = new Dog("Rex", 2);
        animals[1] = new Cat("Kit", 1);

        for(Animal animal:animals){
            System.out.println(animal.getInfo());
            animal.makeSound();

            if(animal instanceof Dog){
                ((Dog) animal).bark();
                ((Dog) animal).swim();
                ((Dog) animal).run();
            } else if(animal instanceof Cat){
                ((Cat) animal).meow();
                ((Cat) animal).run();
            }

        }


    }

}
