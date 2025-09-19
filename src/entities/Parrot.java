package entities;

import interfaces.Feedable;

public class Parrot extends Animal implements Feedable {


//    Construct

    public Parrot(String name, int age) {
        super(name, age);
    }

//    Method

    @Override
    public void makeSound() {
        System.out.println("Hello");
    }
    @Override
    public void feed() {
        System.out.println(getName() + "is eating seed");
    }
}
